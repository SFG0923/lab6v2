package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class CollectionsDemo {

    // Задача 1: Подсчет строк, начинающихся с заданного символа
    public static long countStringsStartingWith(List<String> strings, char symbol) {
        if (strings == null) {
            throw new IllegalArgumentException("Список строк не может быть null");
        }
        return strings.stream()
                .filter(s -> s != null && !s.isEmpty() && s.charAt(0) == symbol)
                .count();
    }
}