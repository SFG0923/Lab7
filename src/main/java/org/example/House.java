package org.example;



import java.io.Serializable;
import java.util.*;

/**
 * Класс House (дом), содержит кадастровый номер, адрес, старшего по дому, список квартир
 *
 * @author Java Developer
 * @version 1.0
 */
public class House implements Serializable {
    private static final long serialVersionUID = 1L;

    private String cadastralNumber;  // Кадастровый номер дома
    private String address;           // Адрес
    private Person headOfHouse;       // Старший по дому
    private List<Flat> flats;         // Список квартир

    /**
     * Конструктор по умолчанию
     */
    public House() {
        this.flats = new ArrayList<>();
    }

    /**
     * Конструктор с параметрами
     *
     * @param cadastralNumber кадастровый номер
     * @param address адрес
     * @param headOfHouse старший по дому
     * @param flats список квартир
     */
    public House(String cadastralNumber, String address, Person headOfHouse, List<Flat> flats) {
        this.cadastralNumber = cadastralNumber;
        this.address = address;
        this.headOfHouse = headOfHouse;
        this.flats = flats != null ? new ArrayList<>(flats) : new ArrayList<>();
    }

    // Геттеры
    public String getCadastralNumber() { return cadastralNumber; }
    public String getAddress() { return address; }
    public Person getHeadOfHouse() { return headOfHouse; }
    public List<Flat> getFlats() { return flats; }

    // Сеттеры
    public void setCadastralNumber(String cadastralNumber) { this.cadastralNumber = cadastralNumber; }
    public void setAddress(String address) { this.address = address; }
    public void setHeadOfHouse(Person headOfHouse) { this.headOfHouse = headOfHouse; }
    public void setFlats(List<Flat> flats) { this.flats = flats != null ? new ArrayList<>(flats) : new ArrayList<>(); }

    /**
     * Добавляет квартиру
     *
     * @param flat квартира
     */
    public void addFlat(Flat flat) {
        if (this.flats == null) {
            this.flats = new ArrayList<>();
        }
        this.flats.add(flat);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        House house = (House) o;
        return Objects.equals(cadastralNumber, house.cadastralNumber) &&
                Objects.equals(address, house.address) &&
                Objects.equals(headOfHouse, house.headOfHouse) &&
                Objects.equals(flats, house.flats);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cadastralNumber, address, headOfHouse, flats);
    }

    @Override
    public String toString() {
        return "House{" +
                "cadastralNumber='" + cadastralNumber + '\'' +
                ", address='" + address + '\'' +
                ", headOfHouse=" + headOfHouse +
                ", flats=" + flats +
                '}';
    }
}