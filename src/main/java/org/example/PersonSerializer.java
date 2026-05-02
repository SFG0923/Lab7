package org.example;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;

import java.io.IOException;

/**
 * Кастомный сериализатор для класса Person
 * Записывает ФИО в виде единого поля "fullName"
 *
 * @author Java Developer
 * @version 1.0
 */
public class PersonSerializer extends StdSerializer<Person> {

    public PersonSerializer() {
        super(Person.class);
    }

    @Override
    public void serialize(Person person, JsonGenerator gen, SerializerProvider provider) throws IOException {
        gen.writeStartObject();

        // Записываем полное имя как одно поле
        gen.writeStringField("fullName", person.getFullName());

        // Записываем дату рождения, если она есть
        if (person.getBirthDate() != null) {
            gen.writeNumberField("birthDate", person.getBirthDate().getTime());
        }

        gen.writeEndObject();
    }
}