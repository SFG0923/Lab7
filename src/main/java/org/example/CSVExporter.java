package org.example;




import java.io.*;
import java.util.List;

/**
 * Класс для сохранения объекта House в CSV файл
 *
 * @author Java Developer
 * @version 1.0
 */
public class CSVExporter {

    private static final String SEPARATOR = ";";

    /**
     * Экспортирует объект House в CSV файл
     * Имя файла: house_кадастровый_номер_дома.csv
     *
     * @param house объект House
     * @param outputDirectory директория для сохранения
     * @throws IOException если произошла ошибка ввода/вывода
     * @throws IllegalArgumentException если параметры некорректны
     */
    public static void exportHouseToCSV(House house, String outputDirectory) throws IOException {
        // Проверка входных параметров
        if (house == null) {
            throw new IllegalArgumentException("Объект House не может быть null");
        }
        if (outputDirectory == null || outputDirectory.trim().isEmpty()) {
            throw new IllegalArgumentException("Директория для сохранения не может быть null или пустой");
        }

        // Формируем имя файла (заменяем недопустимые символы)
        String filename = "house_" + sanitizeFilename(house.getCadastralNumber()) + ".csv";

        // Создаем директорию, если её нет
        File dir = new File(outputDirectory);
        if (!dir.exists() && !dir.mkdirs()) {
            throw new IOException("Не удалось создать директорию: " + outputDirectory);
        }

        File file = new File(dir, filename);

        // Записываем данные в CSV файл
        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            // Секция 1: Данные о доме
            writer.println("Данные о доме");
            writer.println("Кадастровый номер:" + SEPARATOR + "Адрес:" + SEPARATOR + "Старший по дому:");

            String headName = house.getHeadOfHouse() != null ?
                    house.getHeadOfHouse().getFullName() : "";
            writer.println(house.getCadastralNumber() + SEPARATOR +
                    house.getAddress() + SEPARATOR +
                    headName);
            writer.println();

            // Секция 2: Данные о квартирах
            writer.println("Данные о квартирах");
            writer.println("№" + SEPARATOR + "Площадь, кв. м" + SEPARATOR + "Владельцы");

            for (Flat flat : house.getFlats()) {
                String ownersStr = formatOwners(flat.getOwners());
                writer.println(flat.getNumber() + SEPARATOR +
                        flat.getArea() + SEPARATOR +
                        ownersStr);
            }
        }
    }

    /**
     * Форматирует список владельцев для CSV
     *
     * @param owners список владельцев
     * @return строка с именами владельцев через запятую
     */
    private static String formatOwners(List<Person> owners) {
        if (owners == null || owners.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < owners.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Person p = owners.get(i);
            sb.append(p.getLastName()).append(" ");
            sb.append(p.getFirstName().charAt(0)).append(".");
            if (p.getPatronymic() != null && !p.getPatronymic().isEmpty()) {
                sb.append(p.getPatronymic().charAt(0)).append(".");
            }
        }
        return sb.toString();
    }

    /**
     * Очищает имя файла от недопустимых символов
     *
     * @param name исходное имя
     * @return очищенное имя
     */
    private static String sanitizeFilename(String name) {
        if (name == null) return "unknown";
        // Заменяем символы, недопустимые в именах файлов, на подчеркивание
        return name.replaceAll("[^a-zA-Z0-9.-]", "_");
    }
}