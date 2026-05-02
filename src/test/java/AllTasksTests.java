import org.example.*;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.junit.jupiter.api.Test;

import java.io.*;
import java.nio.file.Files;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Все тесты для всех заданий
 * По 5 тестов на каждое задание, включая тесты на исключения
 *
 * @author Java Developer
 * @version 1.0
 */
public class AllTasksTests {

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 1 (Двоичный поток) ====================

    @Test
    void testTask1_WriteAndReadIntArray() throws IOException {
        int[] original = {10, 20, 30, 40, 50};
        int[] result = new int[5];

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        BinaryStreamHandler.writeIntArray(original, baos);

        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        BinaryStreamHandler.readIntArray(result, bais);

        assertArrayEquals(original, result);
    }

    @Test
    void testTask1_WriteAndReadWithNegativeNumbers() throws IOException {
        int[] original = {-100, -50, 0, 50, 100};
        int[] result = new int[5];

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        BinaryStreamHandler.writeIntArray(original, baos);

        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        BinaryStreamHandler.readIntArray(result, bais);

        assertArrayEquals(original, result);
    }

    @Test
    void testTask1_ReadWithNullArray() {
        ByteArrayInputStream bais = new ByteArrayInputStream(new byte[10]);
        assertThrows(IllegalArgumentException.class, () -> {
            BinaryStreamHandler.readIntArray(null, bais);
        });
    }

    @Test
    void testTask1_WriteWithNullStream() {
        int[] array = {1, 2, 3};
        assertThrows(IllegalArgumentException.class, () -> {
            BinaryStreamHandler.writeIntArray(array, null);
        });
    }

    @Test
    void testTask1_ReadMismatchedLength() throws IOException {
        int[] original = {1, 2, 3};
        int[] result = new int[4];

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        BinaryStreamHandler.writeIntArray(original, baos);

        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        assertThrows(IOException.class, () -> {
            BinaryStreamHandler.readIntArray(result, bais);
        });
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 2 (Символьные потоки) ====================

    @Test
    void testTask2_WriteAndReadIntArray() throws IOException {
        int[] original = {1, 2, 3, 4, 5};
        int[] result = new int[5];

        StringWriter stringWriter = new StringWriter();
        CharStreamHandler.writeIntArray(original, stringWriter);

        StringReader stringReader = new StringReader(stringWriter.toString());
        CharStreamHandler.readIntArray(result, stringReader);

        assertArrayEquals(original, result);
    }

    @Test
    void testTask2_WriteAndReadWithNegativeNumbers() throws IOException {
        int[] original = {-10, -20, 0, 30, -40};
        int[] result = new int[5];

        StringWriter stringWriter = new StringWriter();
        CharStreamHandler.writeIntArray(original, stringWriter);

        StringReader stringReader = new StringReader(stringWriter.toString());
        CharStreamHandler.readIntArray(result, stringReader);

        assertArrayEquals(original, result);
    }

    @Test
    void testTask2_ReadWithInvalidData() {
        String invalidData = "1 2 a 4 5";
        StringReader stringReader = new StringReader(invalidData);

        assertThrows(NumberFormatException.class, () -> {
            CharStreamHandler.readIntArray(stringReader);
        });
    }

    @Test
    void testTask2_ReadFromEmptyStream() {
        StringReader stringReader = new StringReader("");

        assertThrows(IOException.class, () -> {
            CharStreamHandler.readIntArray(stringReader);
        });
    }

    @Test
    void testTask2_WriteWithNullWriter() {
        int[] array = {1, 2, 3};
        assertThrows(IllegalArgumentException.class, () -> {
            CharStreamHandler.writeIntArray(array, null);
        });
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 3 (RandomAccessFile) ====================

    @Test
    void testTask3_ReadFromPosition() throws IOException {
        File tempFile = File.createTempFile("test", ".dat");
        tempFile.deleteOnExit();

        int[] original = {100, 200, 300, 400, 500};
        RandomAccessFileHandler.writeIntArrayToFile(tempFile, original);

        int[] result = RandomAccessFileHandler.readIntArrayFromPosition(tempFile, 4, 3);
        assertArrayEquals(new int[]{100, 200, 300}, result);
    }

    @Test
    void testTask3_ReadFromStart() throws IOException {
        File tempFile = File.createTempFile("test", ".dat");
        tempFile.deleteOnExit();

        int[] original = {10, 20, 30, 40, 50};
        RandomAccessFileHandler.writeIntArrayToFile(tempFile, original);

        int[] result = RandomAccessFileHandler.readIntArraySkipHeader(tempFile);
        assertArrayEquals(original, result);
    }

    @Test
    void testTask3_ReadFromInvalidPosition() throws IOException {
        File tempFile = File.createTempFile("test", ".dat");
        tempFile.deleteOnExit();

        int[] original = {1, 2, 3};
        RandomAccessFileHandler.writeIntArrayToFile(tempFile, original);

        assertThrows(IOException.class, () -> {
            RandomAccessFileHandler.readIntArrayFromPosition(tempFile, 100, 5);
        });
    }

    @Test
    void testTask3_ReadFromNonExistentFile() {
        File nonExistentFile = new File("nonexistent.dat");
        assertThrows(FileNotFoundException.class, () -> {
            RandomAccessFileHandler.readIntArraySkipHeader(nonExistentFile);
        });
    }

    @Test
    void testTask3_WriteWithNullFile() {
        int[] array = {1, 2, 3};
        assertThrows(IllegalArgumentException.class, () -> {
            RandomAccessFileHandler.writeIntArrayToFile(null, array);
        });
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 4 (Список файлов по расширению) ====================

    @Test
    void testTask4_ListFilesByExtension() throws IOException {
        File tempDir = Files.createTempDirectory("test").toFile();
        tempDir.deleteOnExit();

        File txt1 = new File(tempDir, "file1.txt");
        File txt2 = new File(tempDir, "file2.txt");
        File java1 = new File(tempDir, "Main.java");

        txt1.createNewFile();
        txt2.createNewFile();
        java1.createNewFile();

        txt1.deleteOnExit();
        txt2.deleteOnExit();
        java1.deleteOnExit();

        List<File> txtFiles = FileExtensionLister.listFilesByExtension(tempDir, "txt");
        assertEquals(2, txtFiles.size());
    }

    @Test
    void testTask4_ListFilesWithDotExtension() throws IOException {
        File tempDir = Files.createTempDirectory("test").toFile();
        tempDir.deleteOnExit();

        File java1 = new File(tempDir, "Main.java");
        java1.createNewFile();
        java1.deleteOnExit();

        List<File> javaFiles = FileExtensionLister.listFilesByExtension(tempDir, ".java");
        assertEquals(1, javaFiles.size());
    }

    @Test
    void testTask4_ListFilesNoMatches() throws IOException {
        File tempDir = Files.createTempDirectory("test").toFile();
        tempDir.deleteOnExit();

        File txt1 = new File(tempDir, "file1.txt");
        txt1.createNewFile();
        txt1.deleteOnExit();

        List<File> pdfFiles = FileExtensionLister.listFilesByExtension(tempDir, "pdf");
        assertEquals(0, pdfFiles.size());
    }

    @Test
    void testTask4_ListFilesNonExistentDirectory() {
        File nonExistentDir = new File("nonexistent_dir");
        assertThrows(FileNotFoundException.class, () -> {
            FileExtensionLister.listFilesByExtension(nonExistentDir, "txt");
        });
    }

    @Test
    void testTask4_ListFilesWithNullDirectory() {
        assertThrows(IllegalArgumentException.class, () -> {
            FileExtensionLister.listFilesByExtension(null, "txt");
        });
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 5 (Поиск по регулярному выражению) ====================

    @Test
    void testTask5_SearchByRegex() throws IOException {
        File tempDir = Files.createTempDirectory("test").toFile();
        tempDir.deleteOnExit();

        File file1 = new File(tempDir, "document_001.txt");
        File file2 = new File(tempDir, "document_002.txt");
        File file3 = new File(tempDir, "image_001.jpg");

        file1.createNewFile();
        file2.createNewFile();
        file3.createNewFile();

        file1.deleteOnExit();
        file2.deleteOnExit();
        file3.deleteOnExit();

        List<File> result = RegexFileSearcher.searchByRegex(tempDir, "document_.*\\.txt");
        assertEquals(2, result.size());
    }

    @Test
    void testTask5_SearchWithSubdirectories() throws IOException {
        File tempDir = Files.createTempDirectory("test").toFile();
        File subDir = new File(tempDir, "subdir");
        subDir.mkdir();

        File file1 = new File(tempDir, "test.txt");
        File file2 = new File(subDir, "test.txt");

        file1.createNewFile();
        file2.createNewFile();

        file1.deleteOnExit();
        file2.deleteOnExit();
        subDir.deleteOnExit();
        tempDir.deleteOnExit();

        List<File> result = RegexFileSearcher.searchByRegex(tempDir, ".*\\.txt");
        assertEquals(2, result.size());
    }

    @Test
    void testTask5_SearchWithNoMatches() throws IOException {
        File tempDir = Files.createTempDirectory("test").toFile();
        tempDir.deleteOnExit();

        File file1 = new File(tempDir, "file.txt");
        file1.createNewFile();
        file1.deleteOnExit();

        List<File> result = RegexFileSearcher.searchByRegex(tempDir, ".*\\.pdf");
        assertEquals(0, result.size());
    }

    @Test
    void testTask5_SearchWithNullDirectory() {
        assertThrows(IllegalArgumentException.class, () -> {
            RegexFileSearcher.searchByRegex(null, ".*");
        });
    }

    @Test
    void testTask5_SearchWithEmptyRegex() {
        File tempDir = new File(".");
        assertThrows(IllegalArgumentException.class, () -> {
            RegexFileSearcher.searchByRegex(tempDir, "");
        });
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 6 (Сериализация House) ====================

    @Test
    void testTask6_SerializeAndDeserializeHouse() throws IOException, ClassNotFoundException {
        Person head = new Person("Иван", "Петров", "Сидорович", new Date());
        List<Flat> flats = new ArrayList<>();
        List<Person> owners = Arrays.asList(new Person("Алексей", "Васечкин", "Иванович", new Date()));
        flats.add(new Flat(1, 45.5, owners));

        House original = new House("12345", "ул. Пушкина, 10", head, flats);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        HouseSerializer.serializeHouse(original, baos);

        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        House deserialized = HouseSerializer.deserializeHouse(bais);

        assertEquals(original.getCadastralNumber(), deserialized.getCadastralNumber());
        assertEquals(original.getAddress(), deserialized.getAddress());
    }

    @Test
    void testTask6_SerializeNullHouse() {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        assertThrows(IllegalArgumentException.class, () -> {
            HouseSerializer.serializeHouse(null, baos);
        });
    }

    @Test
    void testTask6_DeserializeFromNullStream() {
        assertThrows(IllegalArgumentException.class, () -> {
            HouseSerializer.deserializeHouse(null);
        });
    }

    @Test
    void testTask6_SerializeWithEmptyFlats() throws IOException, ClassNotFoundException {
        Person head = new Person("Сидор", "Иванов", "Петрович", new Date());
        House original = new House("99999", "ул. Ленина, 1", head, new ArrayList<>());

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        HouseSerializer.serializeHouse(original, baos);

        ByteArrayInputStream bais = new ByteArrayInputStream(baos.toByteArray());
        House deserialized = HouseSerializer.deserializeHouse(bais);

        assertEquals(0, deserialized.getFlats().size());
    }

    @Test
    void testTask6_DeserializeInvalidData() {
        ByteArrayInputStream bais = new ByteArrayInputStream("invalid data".getBytes());
        assertThrows(IOException.class, () -> {
            HouseSerializer.deserializeHouse(bais);
        });
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 7 (CSV экспорт) ====================

    @Test
    void testTask7_ExportHouseToCSV() throws IOException {
        File tempDir = Files.createTempDirectory("test").toFile();
        tempDir.deleteOnExit();

        Person head = new Person("Иван", "Петров", "Сидорович", new Date());
        List<Person> owners1 = Arrays.asList(new Person("Алексей", "Васечкин", "Иванович", new Date()));
        List<Person> owners2 = Arrays.asList(
                new Person("Иван", "Золотов", "Сергеевич", new Date()),
                new Person("Петр", "Иванов", "Алексеевич", new Date())
        );

        List<Flat> flats = Arrays.asList(
                new Flat(1, 45.5, owners1),
                new Flat(2, 65.0, owners2)
        );

        House house = new House("12345", "г. Омск, пр. Мира, 321", head, flats);

        CSVExporter.exportHouseToCSV(house, tempDir.getAbsolutePath());

        File expectedFile = new File(tempDir, "house_12345.csv");
        assertTrue(expectedFile.exists());
        assertTrue(expectedFile.length() > 0);
    }

    @Test
    void testTask7_ExportNullHouse() {
        assertThrows(IllegalArgumentException.class, () -> {
            CSVExporter.exportHouseToCSV(null, ".");
        });
    }

    @Test
    void testTask7_ExportToNullDirectory() throws IOException {
        Person head = new Person("Тест", "Тестов", "Тестович", new Date());
        House house = new House("111", "Адрес", head, new ArrayList<>());

        assertThrows(IllegalArgumentException.class, () -> {
            CSVExporter.exportHouseToCSV(house, null);
        });
    }

    @Test
    void testTask7_ExportWithSpecialCharsInCadastralNumber() throws IOException {
        File tempDir = Files.createTempDirectory("test").toFile();
        tempDir.deleteOnExit();

        House house = new House("ABC-123/456", "Адрес", null, new ArrayList<>());

        CSVExporter.exportHouseToCSV(house, tempDir.getAbsolutePath());

        File expectedFile = new File(tempDir, "house_ABC-123_456.csv");
        assertTrue(expectedFile.exists());
    }

    @Test
    void testTask7_ExportToNonExistentDirectoryCreatesIt() throws IOException {
        File tempDir = new File(System.getProperty("java.io.tmpdir"), "new_subdir_" + System.currentTimeMillis());

        House house = new House("999", "Адрес", null, new ArrayList<>());

        CSVExporter.exportHouseToCSV(house, tempDir.getAbsolutePath());

        assertTrue(tempDir.exists());
        File expectedFile = new File(tempDir, "house_999.csv");
        assertTrue(expectedFile.exists());

        tempDir.deleteOnExit();
        expectedFile.deleteOnExit();
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 8 (Jackson) ====================

    @Test
    void testTask8_SerializeHouseToJson() throws JsonProcessingException {
        Person head = new Person("Иван", "Петров", "Сидорович", new Date());
        List<Flat> flats = Arrays.asList(new Flat(1, 45.5, new ArrayList<>()));
        House house = new House("12345", "ул. Пушкина, 10", head, flats);

        String json = JacksonHandler.serializeHouseToJson(house);

        assertNotNull(json);
        assertTrue(json.contains("cadastralNumber"));
        assertTrue(json.contains("12345"));
    }

    @Test
    void testTask8_DeserializeHouseFromJson() throws JsonProcessingException {
        String json = "{\"cadastralNumber\":\"67890\",\"address\":\"ул. Лермонтова, 5\",\"headOfHouse\":null,\"flats\":[]}";

        House house = JacksonHandler.deserializeHouseFromJson(json);

        assertEquals("67890", house.getCadastralNumber());
        assertEquals("ул. Лермонтова, 5", house.getAddress());
    }

    @Test
    void testTask8_SerializeNullHouse() {
        assertThrows(IllegalArgumentException.class, () -> {
            JacksonHandler.serializeHouseToJson(null);
        });
    }

    @Test
    void testTask8_DeserializeEmptyJson() {
        assertThrows(IllegalArgumentException.class, () -> {
            JacksonHandler.deserializeHouseFromJson("");
        });
    }

    @Test
    void testTask8_DeserializeInvalidJson() {
        assertThrows(JsonProcessingException.class, () -> {
            JacksonHandler.deserializeHouseFromJson("{invalid json}");
        });
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 9 (Сравнение JSON) ====================

    @Test
    void testTask9_EqualJsonDifferentOrder() throws JsonProcessingException {
        String json1 = "{\"name\":\"John\",\"age\":30,\"city\":\"New York\"}";
        String json2 = "{\"city\":\"New York\",\"age\":30,\"name\":\"John\"}";

        assertTrue(JsonComparator.areJsonEqual(json1, json2));
    }

    @Test
    void testTask9_DifferentJsonValues() throws JsonProcessingException {
        String json1 = "{\"name\":\"John\",\"age\":30}";
        String json2 = "{\"name\":\"Jane\",\"age\":30}";

        assertFalse(JsonComparator.areJsonEqual(json1, json2));
    }

    @Test
    void testTask9_EqualJsonWithNestedObjects() throws JsonProcessingException {
        String json1 = "{\"person\":{\"name\":\"John\",\"age\":30},\"active\":true}";
        String json2 = "{\"active\":true,\"person\":{\"age\":30,\"name\":\"John\"}}";

        assertTrue(JsonComparator.areJsonEqual(json1, json2));
    }

    @Test
    void testTask9_CompareWithNullJson() {
        assertThrows(IllegalArgumentException.class, () -> {
            JsonComparator.areJsonEqual(null, "{}");
        });
    }

    @Test
    void testTask9_CompareWithInvalidJson() {
        assertThrows(JsonProcessingException.class, () -> {
            JsonComparator.areJsonEqual("{invalid", "{}");
        });
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАНИЯ 10 (Кастомные сериализаторы) ====================

    @Test
    void testTask10_SerializeWithCustomSerializer() throws JsonProcessingException {
        Person person = new Person("Иван", "Петров", "Сидорович", new Date());
        String json = CustomJacksonHandler.getObjectMapper().writeValueAsString(person);

        assertTrue(json.contains("fullName"));
        assertTrue(json.contains("Петров Иван Сидорович"));
        assertFalse(json.contains("firstName"));
    }

    @Test
    void testTask10_DeserializeWithCustomDeserializer() throws JsonProcessingException {
        String json = "{\"fullName\":\"Сидоров Петр Иванович\",\"birthDate\":1609459200000}";

        Person person = CustomJacksonHandler.getObjectMapper().readValue(json, Person.class);

        assertEquals("Сидоров", person.getLastName());
        assertEquals("Петр", person.getFirstName());
        assertEquals("Иванович", person.getPatronymic());
    }

    @Test
    void testTask10_SerializeHouseWithCustomPersonSerializer() throws JsonProcessingException {
        Person head = new Person("Анна", "Смирнова", "Петровна", new Date());
        House house = new House("777", "ул. Тверская, 15", head, new ArrayList<>());

        String json = CustomJacksonHandler.serializeHouseToJson(house);

        assertTrue(json.contains("fullName"));
        assertTrue(json.contains("Смирнова Анна Петровна"));
    }

    @Test
    void testTask10_SerializeNullHouse() {
        assertThrows(IllegalArgumentException.class, () -> {
            CustomJacksonHandler.serializeHouseToJson(null);
        });
    }

    @Test
    void testTask10_DeserializeEmptyJson() {
        assertThrows(IllegalArgumentException.class, () -> {
            CustomJacksonHandler.deserializeHouseFromJson("");
        });
    }
}