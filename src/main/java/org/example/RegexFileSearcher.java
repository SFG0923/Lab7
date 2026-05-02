package org.example;


import java.io.*;
import java.util.*;
import java.util.regex.Pattern;

/**
 * Класс для поиска файлов и подкаталогов по регулярному выражению
 * Поиск выполняется рекурсивно во всех подкаталогах
 * Возвращаются абсолютные пути к найденным файлам
 *
 * @author Java Developer
 * @version 1.0
 */
public class RegexFileSearcher {

    /**
     * Выполняет поиск файлов и директорий, имена которых удовлетворяют регулярному выражению
     *
     * @param directory начальная директория для поиска
     * @param regex регулярное выражение для фильтрации имен
     * @return список файлов и директорий с абсолютными путями
     * @throws IOException если произошла ошибка при чтении директории
     * @throws IllegalArgumentException если параметры некорректны
     * @throws FileNotFoundException если директория не существует
     */
    public static List<File> searchByRegex(File directory, String regex) throws IOException {
        // Проверка входных параметров
        if (directory == null) {
            throw new IllegalArgumentException("Директория не может быть null");
        }
        if (regex == null || regex.trim().isEmpty()) {
            throw new IllegalArgumentException("Регулярное выражение не может быть null или пустым");
        }
        if (!directory.exists()) {
            throw new FileNotFoundException("Директория не существует: " + directory.getPath());
        }
        if (!directory.isDirectory()) {
            throw new IllegalArgumentException("Указанный путь не является директорией: " + directory.getPath());
        }

        // Компилируем регулярное выражение для повышения производительности
        Pattern pattern = Pattern.compile(regex);
        List<File> result = new ArrayList<>();

        // Запускаем рекурсивный поиск
        searchRecursive(directory, pattern, result);

        return result;
    }

    /**
     * Рекурсивный метод для обхода директорий
     *
     * @param directory текущая директория
     * @param pattern скомпилированное регулярное выражение
     * @param result список для сбора результатов
     */
    private static void searchRecursive(File directory, Pattern pattern, List<File> result) {
        File[] files = directory.listFiles();

        // Если не удалось прочитать содержимое директории, просто выходим
        if (files == null) {
            return;
        }

        for (File file : files) {
            // Проверяем имя файла/директории на соответствие регулярному выражению
            if (pattern.matcher(file.getName()).matches()) {
                // Добавляем абсолютный путь
                result.add(file.getAbsoluteFile());
            }

            // Если это директория, продолжаем поиск рекурсивно
            if (file.isDirectory()) {
                searchRecursive(file, pattern, result);
            }
        }
    }

    /**
     * Поиск только файлов (исключая директории)
     *
     * @param directory начальная директория
     * @param regex регулярное выражение
     * @return список файлов
     * @throws IOException если произошла ошибка
     */
    public static List<File> searchFilesOnly(File directory, String regex) throws IOException {
        List<File> allMatches = searchByRegex(directory, regex);
        List<File> filesOnly = new ArrayList<>();

        for (File file : allMatches) {
            if (file.isFile()) {
                filesOnly.add(file);
            }
        }

        return filesOnly;
    }

    /**
     * Поиск только директорий (исключая файлы)
     *
     * @param directory начальная директория
     * @param regex регулярное выражение
     * @return список директорий
     * @throws IOException если произошла ошибка
     */
    public static List<File> searchDirectoriesOnly(File directory, String regex) throws IOException {
        List<File> allMatches = searchByRegex(directory, regex);
        List<File> directoriesOnly = new ArrayList<>();

        for (File file : allMatches) {
            if (file.isDirectory()) {
                directoriesOnly.add(file);
            }
        }

        return directoriesOnly;
    }
}