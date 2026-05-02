package org.example;


import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.util.Date;

/**
 * Кастомный десериализатор для класса Person
 * Разбирает поле "fullName" на Фамилию, Имя и Отчество
 *
 * @author Java Developer
 * @version 1.0
 */
public class PersonDeserializer extends StdDeserializer<Person> {

    public PersonDeserializer() {
        super(Person.class);
    }

    @Override
    public Person deserialize(JsonParser parser, DeserializationContext ctxt) throws IOException {
        JsonNode node = parser.getCodec().readTree(parser);

        Person person = new Person();

        // Получаем полное имя
        if (node.has("fullName")) {
            String fullName = node.get("fullName").asText();
            parseFullName(fullName, person);
        }

        // Получаем дату рождения
        if (node.has("birthDate")) {
            long birthTime = node.get("birthDate").asLong();
            person.setBirthDate(new Date(birthTime));
        }

        return person;
    }

    /**
     * Разбирает полное имя на составляющие
     * Ожидаемый формат: "Фамилия Имя Отчество" или "Фамилия Имя"
     *
     * @param fullName полное имя
     * @param person объект для заполнения
     */
    private void parseFullName(String fullName, Person person) {
        if (fullName == null || fullName.trim().isEmpty()) {
            person.setLastName("");
            person.setFirstName("");
            person.setPatronymic("");
            return;
        }

        String[] parts = fullName.trim().split("\\s+");

        switch (parts.length) {
            case 3:
                person.setLastName(parts[0]);
                person.setFirstName(parts[1]);
                person.setPatronymic(parts[2]);
                break;
            case 2:
                person.setLastName(parts[0]);
                person.setFirstName(parts[1]);
                person.setPatronymic("");
                break;
            case 1:
                person.setLastName(parts[0]);
                person.setFirstName("");
                person.setPatronymic("");
                break;
            default:
                person.setLastName(fullName);
                person.setFirstName("");
                person.setPatronymic("");
        }
    }
}