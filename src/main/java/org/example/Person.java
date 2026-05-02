package org.example;



import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * Класс Person (человек), содержит Ф.И.О. и дату рождения
 *
 * @author Java Developer
 * @version 1.0
 */
public class Person implements Serializable {
    private static final long serialVersionUID = 1L;

    private String firstName;   // Имя
    private String lastName;    // Фамилия
    private String patronymic;  // Отчество
    private Date birthDate;     // Дата рождения

    /**
     * Конструктор по умолчанию
     */
    public Person() {}

    /**
     * Конструктор с параметрами
     *
     * @param firstName имя
     * @param lastName фамилия
     * @param patronymic отчество
     * @param birthDate дата рождения
     */
    public Person(String firstName, String lastName, String patronymic, Date birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.patronymic = patronymic;
        this.birthDate = birthDate;
    }

    // Геттеры
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPatronymic() { return patronymic; }
    public Date getBirthDate() { return birthDate; }

    // Сеттеры
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public void setPatronymic(String patronymic) { this.patronymic = patronymic; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    /**
     * Возвращает полное имя (Фамилия Имя Отчество)
     *
     * @return полное имя
     */
    public String getFullName() {
        return lastName + " " + firstName + " " + patronymic;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(firstName, person.firstName) &&
                Objects.equals(lastName, person.lastName) &&
                Objects.equals(patronymic, person.patronymic) &&
                Objects.equals(birthDate, person.birthDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(firstName, lastName, patronymic, birthDate);
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", patronymic='" + patronymic + '\'' +
                ", birthDate=" + birthDate +
                '}';
    }
}