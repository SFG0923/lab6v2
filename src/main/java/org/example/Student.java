package org.example;

public class Student extends Human {
    private String faculty;

    public Student(String lastName, String firstName, String patronymic, int age, String faculty) {
        super(lastName, firstName, patronymic, age);
        if (faculty == null || faculty.trim().isEmpty()) {
            throw new IllegalArgumentException("Название факультета не может быть пустым");
        }
        this.faculty = faculty;
    }

    public String getFaculty() { return faculty; }
    public void setFaculty(String faculty) {
        if (faculty == null || faculty.trim().isEmpty()) {
            throw new IllegalArgumentException("Название факультета не может быть пустым");
        }
        this.faculty = faculty;
    }

    @Override
    public String toString() {
        return super.toString() + ", факультет: " + faculty;
    }
}