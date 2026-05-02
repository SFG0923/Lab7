package org.example;

import java.io.*;

/**
 * Класс для работы с двоичными потоками: запись и чтение массивов целых чисел
 *
 * @author Java Developer
 * @version 1.0
 */
public class BinaryStreamHandler {

    /**
     * Записывает массив целых чисел в двоичный поток
     *
     * @param array массив целых чисел
     * @param outputStream выходной поток
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws IllegalArgumentException если массив или поток null
     */
    public static void writeIntArray(int[] array, OutputStream outputStream) throws IOException {
        // Проверка входных параметров
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }
        if (outputStream == null) {
            throw new IllegalArgumentException("Поток вывода не может быть null");
        }

        // Используем DataOutputStream для записи примитивных типов
        try (DataOutputStream dataOut = new DataOutputStream(outputStream)) {
            // Сначала записываем длину массива
            dataOut.writeInt(array.length);
            // Затем записываем все элементы
            for (int num : array) {
                dataOut.writeInt(num);
            }
            dataOut.flush(); // Принудительная запись данных
        }
    }

    /**
     * Читает массив целых чисел из двоичного потока
     * Предполагается, что массив уже создан, нужно прочитать n чисел,
     * где n — длина массива.
     *
     * @param array массив для заполнения (должен быть создан заранее)
     * @param inputStream входной поток
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws IllegalArgumentException если массив или поток null, или массив пуст
     * @throws EOFException если в потоке недостаточно данных
     */
    public static void readIntArray(int[] array, InputStream inputStream) throws IOException {
        // Проверка входных параметров
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }
        if (array.length == 0) {
            throw new IllegalArgumentException("Массив не может быть пустым");
        }
        if (inputStream == null) {
            throw new IllegalArgumentException("Поток ввода не может быть null");
        }

        // Используем DataInputStream для чтения примитивных типов
        try (DataInputStream dataIn = new DataInputStream(inputStream)) {
            // Читаем ожидаемую длину массива из потока
            int expectedLength = dataIn.readInt();

            // Проверяем соответствие длины
            if (expectedLength != array.length) {
                throw new IOException("Длина массива в потоке (" + expectedLength +
                        ") не соответствует длине предоставленного массива (" + array.length + ")");
            }

            // Заполняем массив
            for (int i = 0; i < array.length; i++) {
                array[i] = dataIn.readInt();
            }
        }
    }
}