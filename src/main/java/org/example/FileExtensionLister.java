package org.example;



import java.io.*;
import java.util.*;

/**
 * Класс для получения списка файлов с заданным расширением в заданном каталоге
 * Поиск в подкаталогах не выполняется
 *
 * @author Java Developer
 * @version 1.0
 */
public class FileExtensionLister {

    /**
     * Возвращает список всех файлов с заданным расширением в указанной директории
     *
     * @param directory директория для поиска
     * @param extension расширение файла (с точкой или без)
     * @return список файлов с заданным расширением
     * @throws IOException если произошла ошибка при чтении директории
     * @throws IllegalArgumentException если директория или расширение null
     * @throws FileNotFoundException если директория не существует
     */
    public static List<File> listFilesByExtension(File directory, String extension) throws IOException {
        // Проверка входных параметров
        if (directory == null) {
            throw new IllegalArgumentException("Директория не может быть null");
        }
        if (extension == null) {
            throw new IllegalArgumentException("Расширение не может быть null");
        }
        if (!directory.exists()) {
            throw new FileNotFoundException("Директория не существует: " + directory.getPath());
        }
        if (!directory.isDirectory()) {
            throw new IllegalArgumentException("Указанный путь не является директорией: " + directory.getPath());
        }

        // Нормализуем расширение (добавляем точку, если её нет)
        String normalizedExt = extension.startsWith(".") ? extension : "." + extension;
        List<File> result = new ArrayList<>();

        // Получаем список файлов в директории
        File[] files = directory.listFiles();

        if (files == null) {
            throw new IOException("Не удалось прочитать содержимое директории: " + directory.getPath());
        }

        // Фильтруем файлы по расширению (без учета регистра)
        for (File file : files) {
            if (file.isFile() && file.getName().toLowerCase().endsWith(normalizedExt.toLowerCase())) {
                result.add(file);
            }
        }

        return result;
    }

    /**
     * Возвращает список всех файлов с заданным расширением (вариант с использованием FileFilter)
     *
     * @param directory директория для поиска
     * @param extension расширение файла
     * @return список файлов
     * @throws IOException если произошла ошибка
     */
    public static List<File> listFilesByExtensionWithFilter(File directory, String extension) throws IOException {
        if (directory == null) {
            throw new IllegalArgumentException("Директория не может быть null");
        }
        if (extension == null) {
            throw new IllegalArgumentException("Расширение не может быть null");
        }
        if (!directory.exists() || !directory.isDirectory()) {
            throw new IllegalArgumentException("Некорректная директория: " + directory.getPath());
        }

        String finalExt = extension.startsWith(".") ? extension.toLowerCase() : "." + extension.toLowerCase();

        // Используем FileFilter для фильтрации
        File[] files = directory.listFiles(new FileFilter() {
            @Override
            public boolean accept(File file) {
                return file.isFile() && file.getName().toLowerCase().endsWith(finalExt);
            }
        });

        if (files == null) {
            return new ArrayList<>();
        }

        return Arrays.asList(files);
    }
}