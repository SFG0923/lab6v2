package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class PhoneBook {
    private Map<Human, List<String>> phoneBook;

    public PhoneBook() {
        this.phoneBook = new HashMap<>();
    }

    // Добавить телефон
    public void addPhone(Human human, String phone) {
        if (human == null) {
            throw new IllegalArgumentException("Человек не может быть null");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new IllegalArgumentException("Номер телефона не может быть пустым");
        }

        phoneBook.computeIfAbsent(human, k -> new ArrayList<>()).add(phone);
    }

    // Удалить телефон
    public boolean removePhone(Human human, String phone) {
        if (human == null || phone == null) {
            return false;
        }

        List<String> phones = phoneBook.get(human);
        if (phones != null) {
            boolean removed = phones.remove(phone);
            if (phones.isEmpty()) {
                phoneBook.remove(human);
            }
            return removed;
        }
        return false;
    }

    // Получить список телефонов по человеку
    public List<String> getPhones(Human human) {
        if (human == null) {
            throw new IllegalArgumentException("Человек не может быть null");
        }

        List<String> phones = phoneBook.get(human);
        return phones != null ? new ArrayList<>(phones) : new ArrayList<>();
    }

    // Найти человека по номеру телефона
    public Human findHumanByPhone(String phone) {
        if (phone == null) {
            return null;
        }

        for (Map.Entry<Human, List<String>> entry : phoneBook.entrySet()) {
            if (entry.getValue().contains(phone)) {
                return entry.getKey();
            }
        }
        return null;
    }

    // Найти всех людей по началу фамилии
    public Map<Human, List<String>> findByLastNamePrefix(String prefix) {
        if (prefix == null) {
            return new HashMap<>();
        }

        Map<Human, List<String>> result = new HashMap<>();
        String upperPrefix = prefix.toUpperCase();

        for (Map.Entry<Human, List<String>> entry : phoneBook.entrySet()) {
            Human human = entry.getKey();
            if (human.getLastName().toUpperCase().startsWith(upperPrefix)) {
                result.put(human, new ArrayList<>(entry.getValue()));
            }
        }
        return result;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("PhoneBook:\n");
        for (Map.Entry<Human, List<String>> entry : phoneBook.entrySet()) {
            sb.append(entry.getKey()).append(": ").append(entry.getValue()).append("\n");
        }
        return sb.toString();
    }
}