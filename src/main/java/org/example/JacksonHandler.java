package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/**
 * Класс для сериализации/десериализации House в JSON с помощью Jackson
 * Используется data binding
 *
 * @author Java Developer
 * @version 1.0
 */
public class JacksonHandler {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    static {
        // Настройка ObjectMapper для красивого вывода
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
    }

    /**
     * Сериализует объект House в JSON строку
     *
     * @param house объект House
     * @return JSON строка
     * @throws JsonProcessingException если ошибка при обработке JSON
     * @throws IllegalArgumentException если house null
     */
    public static String serializeHouseToJson(House house) throws JsonProcessingException {
        if (house == null) {
            throw new IllegalArgumentException("Объект House не может быть null");
        }
        return objectMapper.writeValueAsString(house);
    }

    /**
     * Десериализует JSON строку в объект House
     *
     * @param json JSON строка
     * @return объект House
     * @throws JsonProcessingException если ошибка при обработке JSON
     * @throws IllegalArgumentException если json null или пустой
     */
    public static House deserializeHouseFromJson(String json) throws JsonProcessingException {
        if (json == null || json.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON строка не может быть null или пустой");
        }
        return objectMapper.readValue(json, House.class);
    }

    /**
     * Сериализует объект House в JSON и сохраняет в файл
     *
     * @param house объект House
     * @param file файл для сохранения
     * @throws IOException если ошибка ввода/вывода
     */
    public static void serializeHouseToFile(House house, File file) throws IOException {
        if (house == null) {
            throw new IllegalArgumentException("Объект House не может быть null");
        }
        if (file == null) {
            throw new IllegalArgumentException("Файл не может быть null");
        }
        objectMapper.writeValue(file, house);
    }

    /**
     * Десериализует объект House из JSON файла
     *
     * @param file файл с JSON
     * @return объект House
     * @throws IOException если ошибка ввода/вывода
     */
    public static House deserializeHouseFromFile(File file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("Файл не может быть null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException("Файл не существует: " + file.getPath());
        }
        return objectMapper.readValue(file, House.class);
    }

    /**
     * Получить настроенный ObjectMapper
     *
     * @return ObjectMapper
     */
    public static ObjectMapper getObjectMapper() {
        return objectMapper;
    }
}