package com.example;

import java.util.*;

public class CollectionsDemo {

    public static List<Integer> removeDuplicates(List<Integer> list) {
        return new ArrayList<>(new HashSet<>(list));
    }

    public static void main(String[] args) {
        System.out.println("=== ArrayList ===");
        List<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Cherry");
        arrayList.add("Banana");
        System.out.println("Початковий список: " + arrayList);

        arrayList.remove("Banana");
        System.out.println("Після видалення Banana: " + arrayList);

        System.out.println("\n=== HashSet ===");
        Set<String> hashSet = new HashSet<>();
        hashSet.add("Dog");
        hashSet.add("Cat");
        hashSet.add("Dog");
        System.out.println("HashSet (без дублікатів): " + hashSet);

        System.out.println("\n=== HashMap ===");
        Map<String, Integer> studentGrades = new HashMap<>();
        studentGrades.put("Іван", 75);
        studentGrades.put("Марія", 95);
        studentGrades.put("Олег", 82);
        studentGrades.put("Анна", 60);

        System.out.println("Студенти з оцінкою > 80:");
        for (Map.Entry<String, Integer> entry : studentGrades.entrySet()) {
            if (entry.getValue() > 80) {
                System.out.println(entry.getKey() + " → " + entry.getValue());
            }
        }

        System.out.println("\n=== Remove duplicates from List<Integer> ===");
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> noDuplicates = removeDuplicates(numbers);
        System.out.println("Початковий список: " + numbers);
        System.out.println("Без дублікатів: " + noDuplicates);

        System.out.println("\n=== Performance Test: ArrayList vs LinkedList ===");
        int size = 1_000_00;
        long start, end;

        List<Integer> arrayListPerf = new ArrayList<>();
        start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            arrayListPerf.add(i);
        }
        end = System.nanoTime();
        System.out.println("ArrayList додавання: " + (end - start) / 1_000_000 + " ms");

        List<Integer> linkedListPerf = new LinkedList<>();
        start = System.nanoTime();
        for (int i = 0; i < size; i++) {
            linkedListPerf.add(i);
        }
        end = System.nanoTime();
        System.out.println("LinkedList додавання: " + (end - start) / 1_000_000 + " ms");
    }
}
