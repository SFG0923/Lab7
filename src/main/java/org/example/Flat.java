package org.example;



import java.io.Serializable;
import java.util.*;

/**
 * Класс Flat (квартира), содержит номер, площадь, данные о владельцах
 *
 * @author Java Developer
 * @version 1.0
 */
public class Flat implements Serializable {
    private static final long serialVersionUID = 1L;

    private int number;           // Номер квартиры
    private double area;          // Площадь квартиры
    private List<Person> owners;  // Список владельцев

    /**
     * Конструктор по умолчанию
     */
    public Flat() {
        this.owners = new ArrayList<>();
    }

    /**
     * Конструктор с параметрами
     *
     * @param number номер квартиры
     * @param area площадь
     * @param owners список владельцев
     */
    public Flat(int number, double area, List<Person> owners) {
        this.number = number;
        this.area = area;
        this.owners = owners != null ? new ArrayList<>(owners) : new ArrayList<>();
    }

    // Геттеры
    public int getNumber() { return number; }
    public double getArea() { return area; }
    public List<Person> getOwners() { return owners; }

    // Сеттеры
    public void setNumber(int number) { this.number = number; }
    public void setArea(double area) { this.area = area; }
    public void setOwners(List<Person> owners) { this.owners = owners != null ? new ArrayList<>(owners) : new ArrayList<>(); }

    /**
     * Добавляет владельца
     *
     * @param person владелец
     */
    public void addOwner(Person person) {
        if (this.owners == null) {
            this.owners = new ArrayList<>();
        }
        this.owners.add(person);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Flat flat = (Flat) o;
        return number == flat.number &&
                Double.compare(flat.area, area) == 0 &&
                Objects.equals(owners, flat.owners);
    }

    @Override
    public int hashCode() {
        return Objects.hash(number, area, owners);
    }

    @Override
    public String toString() {
        return "Flat{" +
                "number=" + number +
                ", area=" + area +
                ", owners=" + owners +
                '}';
    }
}