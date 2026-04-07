package org.example;
import java.util.*;
public class Data implements Iterable<Integer> {
    private String name;
    private Group[] groups;

    public Data(String name, Group... groups) {
        if (name == null) {
            throw new IllegalArgumentException("Название не может быть null");
        }
        this.name = name;
        this.groups = groups != null ? groups.clone() : new Group[0];
    }

    public String getName() { return name; }
    public void setName(String name) {
        if (name == null) throw new IllegalArgumentException("Название не может быть null");
        this.name = name;
    }

    public Group[] getGroups() { return groups.clone(); }
    public void setGroups(Group[] groups) {
        this.groups = groups != null ? groups.clone() : new Group[0];
    }

    public int length() { return groups.length; }

    @Override
    public Iterator<Integer> iterator() {
        return new DataIterator();
    }
    public static List<Integer> getAll(Data data) {
        if (data == null) {
            throw new IllegalArgumentException("Data не может быть null");
        }

        List<Integer> result = new ArrayList<>();
        for (Integer num : data) {
            result.add(num);
        }
        return result;
    }
    // Итератор для Data
    private class DataIterator implements Iterator<Integer> {
        private int groupIndex = 0;
        private int dataIndex = 0;

        @Override
        public boolean hasNext() {
            while (groupIndex < groups.length) {
                if (groups[groupIndex] != null && dataIndex < groups[groupIndex].length()) {
                    return true;
                }
                groupIndex++;
                dataIndex = 0;
            }
            return false;
        }

        @Override
        public Integer next() {
            if (!hasNext()) {
                throw new NoSuchElementException("Нет больше элементов");
            }
            return groups[groupIndex].getData()[dataIndex++];
        }
    }

}