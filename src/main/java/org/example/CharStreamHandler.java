package org.example;



import java.io.*;

/**
 * Класс для работы с символьными потоками: запись и чтение массивов целых чисел
 * Числа разделяются пробелами
 *
 * @author Java Developer
 * @version 1.0
 */
public class CharStreamHandler {

    /**
     * Записывает массив целых чисел в символьный поток
     *
     * @param array массив целых чисел
     * @param writer выходной writer
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws IllegalArgumentException если массив или writer null
     */
    public static void writeIntArray(int[] array, Writer writer) throws IOException {
        // Проверка входных параметров
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }
        if (writer == null) {
            throw new IllegalArgumentException("Writer не может быть null");
        }

        // Используем BufferedWriter для эффективной записи
        try (BufferedWriter bufferedWriter = new BufferedWriter(writer)) {
            for (int i = 0; i < array.length; i++) {
                bufferedWriter.write(String.valueOf(array[i]));
                // Добавляем пробел между числами, но не после последнего
                if (i < array.length - 1) {
                    bufferedWriter.write(" ");
                }
            }
            bufferedWriter.flush();
        }
    }

    /**
     * Читает массив целых чисел из символьного потока
     *
     * @param array массив для заполнения (должен быть создан заранее)
     * @param reader входной reader
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws IllegalArgumentException если массив или reader null, или массив пуст
     * @throws NumberFormatException если данные не являются числами
     */
    public static void readIntArray(int[] array, Reader reader) throws IOException {
        // Проверка входных параметров
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не может быть пустым");
        }
        if (reader == null) {
            throw new IllegalArgumentException("Reader не может быть null");
        }

        // Используем BufferedReader для эффективного чтения
        try (BufferedReader bufferedReader = new BufferedReader(reader)) {
            String line = bufferedReader.readLine();

            // Проверка на пустой поток
            if (line == null || line.trim().isEmpty()) {
                throw new IOException("Поток не содержит данных");
            }

            // Разбиваем строку по пробелам
            String[] numbers = line.trim().split("\\s+");

            // Проверяем количество чисел
            if (numbers.length != array.length) {
                throw new IOException("Количество чисел в потоке (" + numbers.length +
                        ") не соответствует длине массива (" + array.length + ")");
            }

            // Парсим числа
            for (int i = 0; i < numbers.length; i++) {
                try {
                    array[i] = Integer.parseInt(numbers[i]);
                } catch (NumberFormatException e) {
                    throw new NumberFormatException("Некорректное число: " + numbers[i]);
                }
            }
        }
    }

    /**
     * Читает массив целых чисел из символьного потока (возвращает новый массив)
     *
     * @param reader входной reader
     * @return массив целых чисел
     * @throws IOException если произошла ошибка ввода/вывода
     */
    public static int[] readIntArray(Reader reader) throws IOException {
        try (BufferedReader bufferedReader = new BufferedReader(reader)) {
            String line = bufferedReader.readLine();

            if (line == null || line.trim().isEmpty()) {
                throw new IOException("Поток не содержит данных");
            }

            String[] numbers = line.trim().split("\\s+");
            int[] array = new int[numbers.length];

            for (int i = 0; i < numbers.length; i++) {
                try {
                    array[i] = Integer.parseInt(numbers[i]);
                } catch (NumberFormatException e) {
                    throw new NumberFormatException("Некорректное число: " + numbers[i]);
                }
            }
            return array;
        }
    }
}