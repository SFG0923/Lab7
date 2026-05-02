package org.example;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;

/**
 * Класс с зарегистрированными кастомными сериализаторами для House, Flat и Person
 *
 * @author Java Developer
 * @version 1.0
 */
public class CustomJacksonHandler {

    private static final ObjectMapper objectMapper;

    static {
        objectMapper = new ObjectMapper();

        // Создаем модуль и регистрируем кастомные сериализаторы/десериализаторы
        SimpleModule module = new SimpleModule("CustomHouseModule");

        // Регистрируем сериализаторы
        module.addSerializer(Person.class, new PersonSerializer());

        // Регистрируем десериализаторы
        module.addDeserializer(Person.class, new PersonDeserializer());

        // Для Flat и House можно использовать стандартные сериализаторы,
        // так как они используют Person с нашими кастомными сериализаторами

        objectMapper.registerModule(module);
    }

    /**
     * Сериализует House в JSON с использованием кастомных сериализаторов
     *
     * @param house объект House
     * @return JSON строка
     * @throws JsonProcessingException если ошибка обработки
     * @throws IllegalArgumentException если house null
     */
    public static String serializeHouseToJson(House house) throws JsonProcessingException {
        if (house == null) {
            throw new IllegalArgumentException("Объект House не может быть null");
        }
        return objectMapper.writeValueAsString(house);
    }

    /**
     * Десериализует JSON в House с использованием кастомных десериализаторов
     *
     * @param json JSON строка
     * @return объект House
     * @throws JsonProcessingException если ошибка обработки
     * @throws IllegalArgumentException если json null или пустой
     */
    public static House deserializeHouseFromJson(String json) throws JsonProcessingException {
        if (json == null || json.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON строка не может быть null или пустой");
        }
        return objectMapper.readValue(json, House.class);
    }

    /**
     * Получить настроенный ObjectMapper
     *
     * @return ObjectMapper
     */
    public static ObjectMapper getObjectMapper() {
        return objectMapper;
    }

    /**
     * Демонстрация работы сериализации
     */
    public static void demoSerialization() throws JsonProcessingException {
        Person person = new Person("Иван", "Петров", "Сидорович", new java.util.Date());
        String json = objectMapper.writeValueAsString(person);
        System.out.println("Сериализация Person с кастомным сериализатором:");
        System.out.println(json);

        String personJson = "{\"fullName\":\"Сидоров Петр Иванович\",\"birthDate\":1609459200000}";
        Person deserialized = objectMapper.readValue(personJson, Person.class);
        System.out.println("Десериализация Person с кастомным десериализатором:");
        System.out.println(deserialized);
    }
}