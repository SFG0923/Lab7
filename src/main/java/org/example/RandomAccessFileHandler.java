package org.example;



import java.io.*;

/**
 * Класс для работы с RandomAccessFile: чтение массива целых чисел с заданной позиции
 *
 * @author Java Developer
 * @version 1.0
 */
public class RandomAccessFileHandler {

    /**
     * Записывает массив целых чисел в файл для последующего чтения через RandomAccessFile
     *
     * @param file файл для записи
     * @param array массив целых чисел
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws IllegalArgumentException если файл или массив null
     */
    public static void writeIntArrayToFile(File file, int[] array) throws IOException {
        // Проверка входных параметров
        if (file == null) {
            throw new IllegalArgumentException("Файл не может быть null");
        }
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }

        // Записываем данные в файл с помощью DataOutputStream
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
            dos.writeInt(array.length);
            for (int num : array) {
                dos.writeInt(num);
            }
        }
    }

    /**
     * Читает массив целых чисел из файла, начиная с заданной позиции
     *
     * @param file файл для чтения
     * @param position позиция в байтах, с которой начинать чтение
     * @param length количество элементов для чтения
     * @return массив прочитанных целых чисел
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws IllegalArgumentException если параметры некорректны
     * @throws FileNotFoundException если файл не существует
     */
    public static int[] readIntArrayFromPosition(File file, long position, int length) throws IOException {
        // Проверка входных параметров
        if (file == null) {
            throw new IllegalArgumentException("Файл не может быть null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException("Файл не существует: " + file.getPath());
        }
        if (length <= 0) {
            throw new IllegalArgumentException("Длина массива должна быть положительной");
        }
        if (position < 0) {
            throw new IllegalArgumentException("Позиция не может быть отрицательной");
        }

        // Используем RandomAccessFile для произвольного доступа
        try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
            long fileLength = raf.length();
            long requiredBytes = (long) length * 4; // каждый int занимает 4 байта

            // Проверяем, что данных достаточно
            if (position + requiredBytes > fileLength) {
                throw new IOException("Недостаточно данных в файле. Требуется " + requiredBytes +
                        " байт, доступно " + (fileLength - position));
            }

            // Перемещаем указатель на заданную позицию
            raf.seek(position);

            // Читаем данные
            int[] array = new int[length];
            for (int i = 0; i < length; i++) {
                array[i] = raf.readInt();
            }
            return array;
        }
    }

    /**
     * Читает массив целых чисел из файла, пропуская заголовок с длиной
     *
     * @param file файл для чтения
     * @return массив прочитанных целых чисел
     * @throws IOException если произошла ошибка ввода/вывода
     */
    public static int[] readIntArraySkipHeader(File file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("Файл не может быть null");
        }

        try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
            // Читаем длину массива из заголовка
            int length = raf.readInt();
            int[] array = new int[length];

            // Читаем сами данные
            for (int i = 0; i < length; i++) {
                array[i] = raf.readInt();
            }
            return array;
        }
    }
}