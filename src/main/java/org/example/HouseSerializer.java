package org.example;



import java.io.*;

/**
 * Сервисный класс с методами для сериализации и десериализации объекта House
 *
 * @author Java Developer
 * @version 1.0
 */
public class HouseSerializer {

    /**
     * Сериализует объект House в поток
     *
     * @param house объект House для сериализации
     * @param outputStream поток вывода
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws IllegalArgumentException если house или outputStream null
     */
    public static void serializeHouse(House house, OutputStream outputStream) throws IOException {
        // Проверка входных параметров
        if (house == null) {
            throw new IllegalArgumentException("Объект House не может быть null");
        }
        if (outputStream == null) {
            throw new IllegalArgumentException("Поток вывода не может быть null");
        }

        // Используем ObjectOutputStream для сериализации
        try (ObjectOutputStream oos = new ObjectOutputStream(outputStream)) {
            oos.writeObject(house);
            oos.flush();
        }
    }

    /**
     * Десериализует объект House из потока
     *
     * @param inputStream поток ввода
     * @return десериализованный объект House
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws ClassNotFoundException если класс не найден
     * @throws IllegalArgumentException если inputStream null
     */
    public static House deserializeHouse(InputStream inputStream) throws IOException, ClassNotFoundException {
        // Проверка входных параметров
        if (inputStream == null) {
            throw new IllegalArgumentException("Поток ввода не может быть null");
        }

        // Используем ObjectInputStream для десериализации
        try (ObjectInputStream ois = new ObjectInputStream(inputStream)) {
            Object obj = ois.readObject();

            // Проверяем тип десериализованного объекта
            if (!(obj instanceof House)) {
                throw new ClassNotFoundException("Прочитанный объект не является типом House");
            }
            return (House) obj;
        }
    }

    /**
     * Сериализует объект House в файл
     *
     * @param house объект House
     * @param file файл для сохранения
     * @throws IOException если произошла ошибка
     */
    public static void serializeHouseToFile(House house, File file) throws IOException {
        if (house == null) {
            throw new IllegalArgumentException("Объект House не может быть null");
        }
        if (file == null) {
            throw new IllegalArgumentException("Файл не может быть null");
        }

        try (FileOutputStream fos = new FileOutputStream(file);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(house);
        }
    }

    /**
     * Десериализует объект House из файла
     *
     * @param file файл для чтения
     * @return десериализованный объект House
     * @throws IOException если произошла ошибка
     * @throws ClassNotFoundException если класс не найден
     */
    public static House deserializeHouseFromFile(File file) throws IOException, ClassNotFoundException {
        if (file == null) {
            throw new IllegalArgumentException("Файл не может быть null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException("Файл не существует: " + file.getPath());
        }

        try (FileInputStream fis = new FileInputStream(file);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            Object obj = ois.readObject();
            if (!(obj instanceof House)) {
                throw new ClassNotFoundException("Прочитанный объект не является типом House");
            }
            return (House) obj;
        }
    }
}