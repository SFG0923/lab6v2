package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class ListDemo {

    // Задача 2: Поиск однофамильцев
    public static List<Human> findSameLastNames(List<Human> humans, Human target) {
        if (humans == null) {
            throw new IllegalArgumentException("Список людей не может быть null");
        }
        if (target == null) {
            throw new IllegalArgumentException("Целевой человек не может быть null");
        }

        return humans.stream()
                .filter(h -> h != null && h.getLastName().equals(target.getLastName()))
                .collect(Collectors.toList());
    }

    // Задача 3: Копия списка без указанного человека (глубокая копия)
    public static List<Human> copyWithoutHuman(List<Human> humans, Human target) {
        if (humans == null) {
            throw new IllegalArgumentException("Список людей не может быть null");
        }

        List<Human> copy = new ArrayList<>();
        for (Human h : humans) {
            if (h != null && !h.equals(target)) {
                // Создаем глубокую копию
                copy.add(new Human(h.getLastName(), h.getFirstName(),
                        h.getPatronymic(), h.getAge()));
            }
        }
        return copy;
    }

    // Задача 4: Поиск множеств, не пересекающихся с заданным
    public static List<Set<Integer>> findNonIntersectingSets(List<Set<Integer>> sets, Set<Integer> targetSet) {
        if (sets == null) {
            throw new IllegalArgumentException("Список множеств не может быть null");
        }
        if (targetSet == null) {
            throw new IllegalArgumentException("Целевое множество не может быть null");
        }

        List<Set<Integer>> result = new ArrayList<>();
        for (Set<Integer> set : sets) {
            if (set != null) {
                // Проверяем, что множества не пересекаются
                boolean intersects = false;
                for (Integer num : set) {
                    if (targetSet.contains(num)) {
                        intersects = true;
                        break;
                    }
                }
                if (!intersects) {
                    result.add(new HashSet<>(set)); // Копия для независимости
                }
            }
        }
        return result;
    }

    // Задача 5: Поиск людей с максимальным возрастом
    public static Set<Human> findPeopleWithMaxAge(List<? extends Human> people) {
        if (people == null || people.isEmpty()) {
            return new HashSet<>();
        }

        int maxAge = people.stream()
                .filter(Objects::nonNull)
                .mapToInt(Human::getAge)
                .max()
                .orElse(-1);

        if (maxAge == -1) {
            return new HashSet<>();
        }

        return people.stream()
                .filter(Objects::nonNull)
                .filter(h -> h.getAge() == maxAge)
                .collect(Collectors.toSet());
    }

    // Задача 6: Итератор по возрастанию ФИО (без сортировки списка)
    public static List<Human> getSortedByFullNameIterator(Set<? extends Human> people) {
        if (people == null) {
            throw new IllegalArgumentException("Множество людей не может быть null");
        }

        List<Human> list = new ArrayList<>(people);
        // Создаем итератор, который будет возвращать элементы в отсортированном порядке
        // Для этого используем TreeSet с компаратором
        TreeSet<Human> sortedSet = new TreeSet<>(
                Comparator.comparing(Human::getLastName)
                        .thenComparing(Human::getFirstName)
                        .thenComparing(Human::getPatronymic)
        );
        sortedSet.addAll(people);
        return new ArrayList<>(sortedSet);
    }
}