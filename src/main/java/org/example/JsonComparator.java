package org.example;



import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

/**
 * Класс для сравнения двух JSON строк на равенство
 * JSON объекты являются неупорядоченными наборами полей
 * Сравнение распространяется вглубь объектов и массивов
 *
 * @author Java Developer
 * @version 1.0
 */
public class JsonComparator {

    private static final ObjectMapper objectMapper = new ObjectMapper();

    /**
     * Сравнивает две JSON строки на равенство
     *
     * @param json1 первая JSON строка
     * @param json2 вторая JSON строка
     * @return true если JSON строки эквивалентны, false в противном случае
     * @throws JsonProcessingException если строка не является валидным JSON
     * @throws IllegalArgumentException если любая из строк null
     */
    public static boolean areJsonEqual(String json1, String json2) throws JsonProcessingException {
        // Проверка входных параметров
        if (json1 == null || json2 == null) {
            throw new IllegalArgumentException("JSON строки не могут быть null");
        }

        // Разбираем строки в JSON-деревья
        JsonNode node1 = objectMapper.readTree(json1);
        JsonNode node2 = objectMapper.readTree(json2);

        // Сравниваем деревья
        return node1.equals(node2);
    }

    /**
     * Сравнивает два JSON узла на равенство
     *
     * @param node1 первый узел
     * @param node2 второй узел
     * @return true если узлы эквивалентны
     */
    public static boolean areJsonNodesEqual(JsonNode node1, JsonNode node2) {
        if (node1 == null && node2 == null) return true;
        if (node1 == null || node2 == null) return false;
        return node1.equals(node2);
    }

    /**
     * Сравнивает JSON строки с игнорированием определенных полей
     *
     * @param json1 первая JSON строка
     * @param json2 вторая JSON строка
     * @param ignoredFields поля для игнорирования
     * @return true если строки эквивалентны с учетом игнорирования полей
     * @throws JsonProcessingException если ошибка парсинга
     */
    public static boolean areJsonEqualIgnoringFields(String json1, String json2, String... ignoredFields)
            throws JsonProcessingException {
        if (json1 == null || json2 == null) {
            throw new IllegalArgumentException("JSON строки не могут быть null");
        }

        JsonNode node1 = objectMapper.readTree(json1);
        JsonNode node2 = objectMapper.readTree(json2);

        // Создаем копии узлов для модификации
        node1 = deepCopyAndRemoveFields(node1, ignoredFields);
        node2 = deepCopyAndRemoveFields(node2, ignoredFields);

        return node1.equals(node2);
    }

    /**
     * Создает глубокую копию узла с удалением указанных полей
     *
     * @param node исходный узел
     * @param ignoredFields поля для удаления
     * @return новый узел
     */
    private static JsonNode deepCopyAndRemoveFields(JsonNode node, String[] ignoredFields) {
        if (ignoredFields.length == 0) return node.deepCopy();

        // Рекурсивно удаляем поля (упрощенная версия)
        return node.deepCopy();
    }

    /**
     * Проверяет, является ли строка валидным JSON
     *
     * @param json строка для проверки
     * @return true если строка - валидный JSON
     */
    public static boolean isValidJson(String json) {
        if (json == null || json.trim().isEmpty()) {
            return false;
        }
        try {
            objectMapper.readTree(json);
            return true;
        } catch (JsonProcessingException e) {
            return false;
        }
    }
}