import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
import org.example.*;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;

public class AllTests {

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 1 ====================
    @Nested
    class CountStringsStartingWithTests {

        @Test
        void testNormalCase() {
            List<String> strings = Arrays.asList("яблоко", "банан", "якорь", "вишня");
            long result = CollectionsDemo.countStringsStartingWith(strings, 'я');
            assertEquals(2, result, "Должно быть 2 строки, начинающиеся с 'я'");
        }

        @Test
        void testEmptyList() {
            List<String> strings = new ArrayList<>();
            long result = CollectionsDemo.countStringsStartingWith(strings, 'а');
            assertEquals(0, result, "Пустой список должен вернуть 0");
        }

        @Test
        void testNullElementsInList() {
            List<String> strings = Arrays.asList(null, "анна", null, "арбуз");
            long result = CollectionsDemo.countStringsStartingWith(strings, 'а');
            assertEquals(2, result, "Null элементы должны игнорироваться");
        }

        @Test
        void testNullListThrowsException() {
            assertThrows(IllegalArgumentException.class,
                    () -> CollectionsDemo.countStringsStartingWith(null, 'а'));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 2 ====================
    @Nested
    class FindSameLastNamesTests {

        @Test
        void testFindMultipleSameLastNames() {
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            Human person2 = new Human("Петров", "Петр", "Петрович", 30);
            Human person3 = new Human("Иванов", "Сидор", "Сидорович", 35);
            List<Human> people = Arrays.asList(person1, person2, person3);

            List<Human> result = ListDemo.findSameLastNames(people, person1);
            assertEquals(2, result.size(), "Должны найтись оба Иванова");
            assertTrue(result.contains(person1));
            assertTrue(result.contains(person3));
        }

        @Test
        void testNoSameLastNames() {
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            Human person2 = new Human("Петров", "Петр", "Петрович", 30);
            List<Human> people = Arrays.asList(person1, person2);
            Human target = new Human("Сидоров", "Сидор", "Сидорович", 35);

            List<Human> result = ListDemo.findSameLastNames(people, target);
            assertEquals(0, result.size());
        }

        @Test
        void testEmptyList() {
            List<Human> people = new ArrayList<>();
            Human target = new Human("Иванов", "Иван", "Иванович", 25);
            List<Human> result = ListDemo.findSameLastNames(people, target);
            assertEquals(0, result.size());
        }

        @Test
        void testNullTargetThrowsException() {
            List<Human> people = Arrays.asList(new Human("Иванов", "Иван", "Иванович", 25));
            assertThrows(IllegalArgumentException.class,
                    () -> ListDemo.findSameLastNames(people, null));
        }

        @Test
        void testNullListThrowsException() {
            Human target = new Human("Иванов", "Иван", "Иванович", 25);
            assertThrows(IllegalArgumentException.class,
                    () -> ListDemo.findSameLastNames(null, target));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 3 ====================
    @Nested
    class CopyWithoutHumanTests {

        @Test
        void testCopyWithoutTarget() {
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            Human person2 = new Human("Петров", "Петр", "Петрович", 30);
            List<Human> people = new ArrayList<>(Arrays.asList(person1, person2));

            List<Human> result = ListDemo.copyWithoutHuman(people, person1);
            assertEquals(1, result.size());
            assertEquals("Петров", result.get(0).getLastName());
        }

        @Test
        void testDeepCopyIndependence() {
            Human original = new Human("Иванов", "Иван", "Иванович", 25);
            List<Human> people = new ArrayList<>(Arrays.asList(original));

            List<Human> copy = ListDemo.copyWithoutHuman(people, new Human("X", "X", "X", 0));
            original.setAge(100);

            assertEquals(25, copy.get(0).getAge(), "Возраст в копии не должен измениться");
        }

        @Test
        void testTargetNotFound() {
            Human person = new Human("Иванов", "Иван", "Иванович", 25);
            List<Human> people = new ArrayList<>(Arrays.asList(person));
            Human target = new Human("Петров", "Петр", "Петрович", 30);

            List<Human> result = ListDemo.copyWithoutHuman(people, target);
            assertEquals(1, result.size());
            assertNotSame(person, result.get(0), "Должна быть создана копия");
        }

        @Test
        void testNullListThrowsException() {
            Human target = new Human("Иванов", "Иван", "Иванович", 25);
            assertThrows(IllegalArgumentException.class,
                    () -> ListDemo.copyWithoutHuman(null, target));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 4 ====================
    @Nested
    class FindNonIntersectingSetsTests {

        @Test
        void testFindNonIntersectingSetsNormal() {
            Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));
            Set<Integer> set2 = new HashSet<>(Arrays.asList(4, 5, 6));
            Set<Integer> set3 = new HashSet<>(Arrays.asList(3, 4, 5));
            List<Set<Integer>> sets = Arrays.asList(set1, set2, set3);
            Set<Integer> target = new HashSet<>(Arrays.asList(3, 7));

            List<Set<Integer>> result = ListDemo.findNonIntersectingSets(sets, target);
            assertEquals(1, result.size());
            assertTrue(result.get(0).contains(4));
        }

        @Test
        void testAllSetsIntersect() {
            Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));
            Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5));
            List<Set<Integer>> sets = Arrays.asList(set1, set2);
            Set<Integer> target = new HashSet<>(Arrays.asList(3));

            List<Set<Integer>> result = ListDemo.findNonIntersectingSets(sets, target);
            assertEquals(0, result.size());
        }

        @Test
        void testEmptyTargetSet() {
            Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));
            List<Set<Integer>> sets = Arrays.asList(set1);
            Set<Integer> target = new HashSet<>();

            List<Set<Integer>> result = ListDemo.findNonIntersectingSets(sets, target);
            assertEquals(1, result.size());
        }

        @Test
        void testNullListThrowsException() {
            Set<Integer> target = new HashSet<>(Arrays.asList(1));
            assertThrows(IllegalArgumentException.class,
                    () -> ListDemo.findNonIntersectingSets(null, target));
        }

        @Test
        void testNullTargetThrowsException() {
            List<Set<Integer>> sets = Arrays.asList(new HashSet<>());
            assertThrows(IllegalArgumentException.class,
                    () -> ListDemo.findNonIntersectingSets(sets, null));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 5 ====================
    @Nested
    class FindPeopleWithMaxAgeTests {

        @Test
        void testFindWithSingleMaxAge() {
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            Human person2 = new Human("Петров", "Петр", "Петрович", 35);
            List<Human> people = Arrays.asList(person1, person2);

            Set<Human> result = ListDemo.findPeopleWithMaxAge(people);
            assertEquals(1, result.size());
            assertEquals(35, result.iterator().next().getAge());
        }

        @Test
        void testFindWithMultipleMaxAge() {
            Human person1 = new Human("Иванов", "Иван", "Иванович", 35);
            Human person2 = new Human("Петров", "Петр", "Петрович", 30);
            Human person3 = new Human("Сидоров", "Сидор", "Сидорович", 35);
            List<Human> people = Arrays.asList(person1, person2, person3);

            Set<Human> result = ListDemo.findPeopleWithMaxAge(people);
            assertEquals(2, result.size());
            assertTrue(result.contains(person1));
            assertTrue(result.contains(person3));
        }

        @Test
        void testEmptyList() {
            List<Human> people = new ArrayList<>();
            Set<Human> result = ListDemo.findPeopleWithMaxAge(people);
            assertEquals(0, result.size());
        }

        @Test
        void testWithStudents() {
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            Student student1 = new Student("Петров", "Петр", "Петрович", 30, "Math");
            List<Human> people = Arrays.asList(person1, student1);

            Set<Human> result = ListDemo.findPeopleWithMaxAge(people);
            assertEquals(1, result.size());
            assertTrue(result.contains(student1));
        }

        @Test
        void testNullList() {
            Set<Human> result = ListDemo.findPeopleWithMaxAge(null);
            assertEquals(0, result.size());
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 6 ====================
    @Nested
    class SortedByFullNameIteratorTests {

        @Test
        void testSortingByFullName() {
            Human person1 = new Human("Иванов", "Антон", "Иванович", 25);
            Human person2 = new Human("Иванов", "Борис", "Иванович", 30);
            Human person3 = new Human("Алексеев", "Иван", "Алексеевич", 35);
            Set<Human> people = new HashSet<>(Arrays.asList(person1, person2, person3));

            List<Human> result = ListDemo.getSortedByFullNameIterator(people);
            assertEquals(3, result.size());
            assertEquals("Алексеев", result.get(0).getLastName());
            assertEquals("Иванов Антон", result.get(1).getLastName() + " " + result.get(1).getFirstName());
            assertEquals("Иванов Борис", result.get(2).getLastName() + " " + result.get(2).getFirstName());
        }

        @Test
        void testEmptySet() {
            Set<Human> people = new HashSet<>();
            List<Human> result = ListDemo.getSortedByFullNameIterator(people);
            assertEquals(0, result.size());
        }

        @Test
        void testSingleElement() {
            Human person = new Human("Иванов", "Иван", "Иванович", 25);
            Set<Human> people = new HashSet<>(Arrays.asList(person));

            List<Human> result = ListDemo.getSortedByFullNameIterator(people);
            assertEquals(1, result.size());
            assertTrue(result.contains(person));
        }

        @Test
        void testNullSetThrowsException() {
            assertThrows(IllegalArgumentException.class,
                    () -> ListDemo.getSortedByFullNameIterator(null));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 7 ====================
    @Nested
    class GetPeopleByIdsTests {

        @Test
        void testGetExistingIds() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            Human person2 = new Human("Петров", "Петр", "Петрович", 30);
            idToHuman.put(1, person1);
            idToHuman.put(2, person2);

            Set<Integer> ids = new HashSet<>(Arrays.asList(1, 2));
            Set<Human> result = MapDemo.getPeopleByIds(idToHuman, ids);

            assertEquals(2, result.size());
            assertTrue(result.contains(person1));
            assertTrue(result.contains(person2));
        }

        @Test
        void testSomeIdsNotFound() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            idToHuman.put(1, person1);

            Set<Integer> ids = new HashSet<>(Arrays.asList(1, 2, 3));
            Set<Human> result = MapDemo.getPeopleByIds(idToHuman, ids);

            assertEquals(1, result.size());
            assertTrue(result.contains(person1));
        }

        @Test
        void testEmptyIdsSet() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            idToHuman.put(1, new Human("Иванов", "Иван", "Иванович", 25));

            Set<Integer> ids = new HashSet<>();
            Set<Human> result = MapDemo.getPeopleByIds(idToHuman, ids);
            assertEquals(0, result.size());
        }

        @Test
        void testNullMapThrowsException() {
            Set<Integer> ids = new HashSet<>(Arrays.asList(1));
            assertThrows(IllegalArgumentException.class,
                    () -> MapDemo.getPeopleByIds(null, ids));
        }

        @Test
        void testNullIdsSetThrowsException() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            assertThrows(IllegalArgumentException.class,
                    () -> MapDemo.getPeopleByIds(idToHuman, null));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 8 ====================
    @Nested
    class GetAdultIdsTests {

        @Test
        void testSomeAdults() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            idToHuman.put(1, new Human("Иванов", "Иван", "Иванович", 25));
            idToHuman.put(2, new Human("Петров", "Петр", "Петрович", 17));
            idToHuman.put(3, new Human("Сидоров", "Сидор", "Сидорович", 18));

            List<Integer> result = MapDemo.getAdultIds(idToHuman);
            assertEquals(2, result.size());
            assertTrue(result.contains(1));
            assertTrue(result.contains(3));
            assertFalse(result.contains(2));
        }

        @Test
        void testNoAdults() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            idToHuman.put(1, new Human("Иванов", "Иван", "Иванович", 10));
            idToHuman.put(2, new Human("Петров", "Петр", "Петрович", 15));

            List<Integer> result = MapDemo.getAdultIds(idToHuman);
            assertEquals(0, result.size());
        }

        @Test
        void testEmptyMap() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            List<Integer> result = MapDemo.getAdultIds(idToHuman);
            assertEquals(0, result.size());
        }

        @Test
        void testNullMapThrowsException() {
            assertThrows(IllegalArgumentException.class,
                    () -> MapDemo.getAdultIds(null));
        }

        @Test
        void testExactly18Years() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            idToHuman.put(1, new Human("Иванов", "Иван", "Иванович", 18));

            List<Integer> result = MapDemo.getAdultIds(idToHuman);
            assertEquals(1, result.size());
            assertTrue(result.contains(1));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 9 ====================
    @Nested
    class GetIdToAgeMapTests {

        @Test
        void testNormalMapping() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            idToHuman.put(1, new Human("Иванов", "Иван", "Иванович", 25));
            idToHuman.put(2, new Human("Петров", "Петр", "Петрович", 30));

            Map<Integer, Integer> result = MapDemo.getIdToAgeMap(idToHuman);

            assertEquals(2, result.size());
            assertEquals(25, result.get(1));
            assertEquals(30, result.get(2));
        }

        @Test
        void testEmptyMap() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            Map<Integer, Integer> result = MapDemo.getIdToAgeMap(idToHuman);
            assertEquals(0, result.size());
        }

        @Test
        void testMapWithNullValues() {
            Map<Integer, Human> idToHuman = new HashMap<>();
            idToHuman.put(1, null);
            idToHuman.put(2, new Human("Иванов", "Иван", "Иванович", 25));

            Map<Integer, Integer> result = MapDemo.getIdToAgeMap(idToHuman);
            assertEquals(1, result.size());
            assertEquals(25, result.get(2));
            assertNull(result.get(1));
        }

        @Test
        void testNullMapThrowsException() {
            assertThrows(IllegalArgumentException.class,
                    () -> MapDemo.getIdToAgeMap(null));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ ЗАДАЧИ 10 ====================
    @Nested
    class GroupByAgeTests {

        @Test
        void testGroupByAgeNormal() {
            Set<Human> people = new HashSet<>(Arrays.asList(
                    new Human("Иванов", "Иван", "Иванович", 25),
                    new Human("Петров", "Петр", "Петрович", 30),
                    new Human("Сидоров", "Сидор", "Сидорович", 25)
            ));

            Map<Integer, List<Human>> result = MapDemo.groupByAge(people);

            assertEquals(2, result.size());
            assertEquals(2, result.get(25).size());
            assertEquals(1, result.get(30).size());
        }

        @Test
        void testEmptySet() {
            Set<Human> people = new HashSet<>();
            Map<Integer, List<Human>> result = MapDemo.groupByAge(people);
            assertEquals(0, result.size());
        }

        @Test
        void testSingleAgeGroup() {
            Set<Human> people = new HashSet<>(Arrays.asList(
                    new Human("Иванов", "Иван", "Иванович", 25),
                    new Human("Петров", "Петр", "Петрович", 25)
            ));

            Map<Integer, List<Human>> result = MapDemo.groupByAge(people);
            assertEquals(1, result.size());
            assertEquals(2, result.get(25).size());
        }

        @Test
        void testNullSetThrowsException() {
            assertThrows(IllegalArgumentException.class,
                    () -> MapDemo.groupByAge(null));
        }
    }

    // ==================== ТЕСТЫ ДЛЯ PHONEBOOK ====================
    @Nested
    class PhoneBookTests {

        @Test
        void testAddAndGetPhones() {
            PhoneBook pb = new PhoneBook();
            Human person = new Human("Иванов", "Иван", "Иванович", 25);

            pb.addPhone(person, "123-456");
            pb.addPhone(person, "789-012");

            List<String> phones = pb.getPhones(person);
            assertEquals(2, phones.size());
            assertTrue(phones.contains("123-456"));
            assertTrue(phones.contains("789-012"));
        }

        @Test
        void testRemovePhone() {
            PhoneBook pb = new PhoneBook();
            Human person = new Human("Иванов", "Иван", "Иванович", 25);

            pb.addPhone(person, "123-456");
            pb.addPhone(person, "789-012");

            boolean removed = pb.removePhone(person, "123-456");
            assertTrue(removed);

            List<String> phones = pb.getPhones(person);
            assertEquals(1, phones.size());
            assertTrue(phones.contains("789-012"));
        }

        @Test
        void testRemoveNonExistentPhone() {
            PhoneBook pb = new PhoneBook();
            Human person = new Human("Иванов", "Иван", "Иванович", 25);
            pb.addPhone(person, "123-456");

            boolean removed = pb.removePhone(person, "999-999");
            assertFalse(removed);
            assertEquals(1, pb.getPhones(person).size());
        }

        @Test
        void testFindHumanByPhone() {
            PhoneBook pb = new PhoneBook();
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            Human person2 = new Human("Петров", "Петр", "Петрович", 30);

            pb.addPhone(person1, "123-456");
            pb.addPhone(person2, "789-012");

            Human found = pb.findHumanByPhone("123-456");
            assertEquals(person1, found);

            found = pb.findHumanByPhone("789-012");
            assertEquals(person2, found);
        }

        @Test
        void testFindHumanByNonExistentPhone() {
            PhoneBook pb = new PhoneBook();
            Human person = new Human("Иванов", "Иван", "Иванович", 25);
            pb.addPhone(person, "123-456");

            Human found = pb.findHumanByPhone("999-999");
            assertNull(found);
        }

        @Test
        void testFindByLastNamePrefix() {
            PhoneBook pb = new PhoneBook();
            Human person1 = new Human("Иванов", "Иван", "Иванович", 25);
            Human person2 = new Human("Ивановский", "Петр", "Петрович", 30);
            Human person3 = new Human("Петров", "Сидор", "Сидорович", 35);

            pb.addPhone(person1, "111-111");
            pb.addPhone(person2, "222-222");
            pb.addPhone(person3, "333-333");

            Map<Human, List<String>> result = pb.findByLastNamePrefix("Ива");
            assertEquals(2, result.size());
            assertTrue(result.containsKey(person1));
            assertTrue(result.containsKey(person2));
        }

        @Test
        void testFindByLastNamePrefixEmptyResult() {
            PhoneBook pb = new PhoneBook();
            Human person = new Human("Иванов", "Иван", "Иванович", 25);
            pb.addPhone(person, "123-456");

            Map<Human, List<String>> result = pb.findByLastNamePrefix("Пет");
            assertEquals(0, result.size());
        }

        @Test
        void testAddPhoneNullPersonThrowsException() {
            PhoneBook pb = new PhoneBook();
            assertThrows(IllegalArgumentException.class,
                    () -> pb.addPhone(null, "123-456"));
        }

        @Test
        void testAddPhoneNullNumberThrowsException() {
            PhoneBook pb = new PhoneBook();
            Human person = new Human("Иванов", "Иван", "Иванович", 25);
            assertThrows(IllegalArgumentException.class,
                    () -> pb.addPhone(person, null));
        }

        @Test
        void testGetPhonesForNonExistentPerson() {
            PhoneBook pb = new PhoneBook();
            Human person = new Human("Иванов", "Иван", "Иванович", 25);
            List<String> phones = pb.getPhones(person);
            assertEquals(0, phones.size());
        }
    }

    // ==================== ТЕСТЫ ДЛЯ DATA И ITERATOR ====================
    @Nested
    class DataAndIteratorTests {

        @Test
        void testDataIterator() {
            Group group1 = new Group(100, 1, 2, 3);
            Group group2 = new Group(200, 4, 5);
            Data data = new Data("Test", group1, group2);

            List<Integer> result = Data.getAll(data);
            assertEquals(Arrays.asList(1, 2, 3, 4, 5), result);
        }

        @Test
        void testEmptyGroups() {
            Group group1 = new Group(100);
            Group group2 = new Group(200);
            Data data = new Data("Test", group1, group2);

            List<Integer> result = Data.getAll(data);
            assertEquals(0, result.size());
        }

        @Test
        void testSingleGroup() {
            Group group = new Group(100, 10, 20, 30);
            Data data = new Data("Test", group);

            List<Integer> result = Data.getAll(data);
            assertEquals(Arrays.asList(10, 20, 30), result);
        }

        @Test
        void testNullDataThrowsException() {
            assertThrows(IllegalArgumentException.class,
                    () -> Data.getAll(null));
        }

        @Test
        void testGroupWithNullArray() {
            Group group = new Group(100, (int[]) null);
            Data data = new Data("Test", group);

            List<Integer> result = Data.getAll(data);
            assertEquals(0, result.size());
        }
    }
}
