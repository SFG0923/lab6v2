package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class MapDemo {

    // Задача 7: Получение людей по идентификаторам
    public static Set<Human> getPeopleByIds(Map<Integer, Human> idToHuman, Set<Integer> ids) {
        if (idToHuman == null) {
            throw new IllegalArgumentException("Отображение не может быть null");
        }
        if (ids == null) {
            throw new IllegalArgumentException("Множество ID не может быть null");
        }

        Set<Human> result = new HashSet<>();
        for (Integer id : ids) {
            if (id != null && idToHuman.containsKey(id)) {
                result.add(idToHuman.get(id));
            }
        }
        return result;
    }

    // Задача 8: Список ID людей старше 18 лет
    public static List<Integer> getAdultIds(Map<Integer, Human> idToHuman) {
        if (idToHuman == null) {
            throw new IllegalArgumentException("Отображение не может быть null");
        }

        return idToHuman.entrySet().stream()
                .filter(entry -> entry.getValue() != null && entry.getValue().getAge() >= 18)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

    // Задача 9: Отображение ID -> возраст
    public static Map<Integer, Integer> getIdToAgeMap(Map<Integer, Human> idToHuman) {
        if (idToHuman == null) {
            throw new IllegalArgumentException("Отображение не может быть null");
        }

        Map<Integer, Integer> result = new HashMap<>();
        for (Map.Entry<Integer, Human> entry : idToHuman.entrySet()) {
            if (entry.getValue() != null) {
                result.put(entry.getKey(), entry.getValue().getAge());
            }
        }
        return result;
    }

    // Задача 10: Отображение возраст -> список людей
    public static Map<Integer, List<Human>> groupByAge(Set<Human> people) {
        if (people == null) {
            throw new IllegalArgumentException("Множество людей не может быть null");
        }

        Map<Integer, List<Human>> result = new HashMap<>();
        for (Human human : people) {
            if (human != null) {
                result.computeIfAbsent(human.getAge(), k -> new ArrayList<>()).add(human);
            }
        }
        return result;
    }

    // Задача 11: Сложное отображение (возраст -> (буква -> список людей))
    public static Map<Integer, Map<Character, List<Human>>> groupByAgeAndFirstLetter(Set<Human> people) {
        if (people == null) {
            throw new IllegalArgumentException("Множество людей не может быть null");
        }

        Map<Integer, Map<Character, List<Human>>> result = new HashMap<>();

        for (Human human : people) {
            if (human != null && human.getLastName() != null && !human.getLastName().isEmpty()) {
                int age = human.getAge();
                char firstLetter = Character.toUpperCase(human.getLastName().charAt(0));

                result.computeIfAbsent(age, k -> new HashMap<>())
                        .computeIfAbsent(firstLetter, k -> new ArrayList<>())
                        .add(human);
            }
        }

        // Сортируем списки по ФИО по убыванию
        for (Map<Character, List<Human>> ageMap : result.values()) {
            for (List<Human> list : ageMap.values()) {
                list.sort((h1, h2) -> h2.getFullName().compareTo(h1.getFullName()));
            }
        }

        return result;
    }
}