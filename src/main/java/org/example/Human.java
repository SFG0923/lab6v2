package org.example;

import java.util.Objects;

public class Human {
    private String lastName;    // фамилия
    private String firstName;   // имя
    private String patronymic;  // отчество
    private int age;

    // Конструкторы
    public Human(String lastName, String firstName, String patronymic, int age) {
        if (lastName == null || firstName == null || patronymic == null) {
            throw new IllegalArgumentException("ФИО не может быть null");
        }
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Возраст должен быть от 0 до 150");
        }
        this.lastName = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
        this.age = age;
    }

    // Геттеры и сеттеры
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName == null) throw new IllegalArgumentException("Фамилия не может быть null");
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName == null) throw new IllegalArgumentException("Имя не может быть null");
        this.firstName = firstName;
    }

    public String getPatronymic() { return patronymic; }
    public void setPatronymic(String patronymic) {
        if (patronymic == null) throw new IllegalArgumentException("Отчество не может быть null");
        this.patronymic = patronymic;
    }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 0 || age > 150) throw new IllegalArgumentException("Возраст должен быть от 0 до 150");
        this.age = age;
    }

    public String getFullName() {
        return lastName + " " + firstName + " " + patronymic;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Human human = (Human) o;
        return age == human.age &&
                Objects.equals(lastName, human.lastName) &&
                Objects.equals(firstName, human.firstName) &&
                Objects.equals(patronymic, human.patronymic);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lastName, firstName, patronymic, age);
    }

    @Override
    public String toString() {
        return String.format("%s %s %s (возраст: %d)", lastName, firstName, patronymic, age);
    }
}