package pz2;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n=== Меню ===");
            System.out.println("1. Додати студента");
            System.out.println("2. Показати всіх студентів");
            System.out.println("3. Кількість студентів");
            System.out.println("4. Вийти");
            System.out.print("Виберіть дію: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Введіть ім'я: ");
                    String name = scanner.nextLine();

                    System.out.print("Введіть вік: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Введіть спеціальність: ");
                    String major = scanner.nextLine();

                    Student newStudent = new Student(name, age, major);
                    students.add(newStudent);

                    System.out.println("Студента додано!");
                }

                case 2 -> {
                    if (students.isEmpty()) {
                        System.out.println("Список студентів порожній.");
                    } else {
                        System.out.println("\n--===Список студентів===--");
                        for (Student st : students) {
                            st.printInfo();
                        }
                    }
                }

                case 3 -> System.out.println("Загальна кількість студентів: " + Student.getStudentCount());

                case 4 -> {
                    System.out.println("Завершення програми.");
                    return;
                }

                default -> System.out.println("Невірний вибір!");
            }
        }
    }
}
