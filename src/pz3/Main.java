package pz3;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Main {

    private static List<Employee> employees = new ArrayList<>();
    private static StorageService storageService = new StorageService();

    public static void main(String[] args) {
        employees = storageService.loadEmployees();

        while (true) {
            String menu = "Выберите действие:\n" +
                    "1. Добавить сотрудника\n" +
                    "2. Показать всех сотрудников\n" +
                    "3. Выход и сохранение";

            String choice = JOptionPane.showInputDialog(null, menu, "Меню", JOptionPane.QUESTION_MESSAGE);

            if (choice == null) {
                storageService.saveEmployees(employees);
                break;
            }

            switch (choice) {
                case "1":
                    addEmployee();
                    break;
                case "2":
                    showEmployees();
                    break;
                case "3":
                    storageService.saveEmployees(employees);
                    System.exit(0);
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Неверный выбор!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private static void addEmployee() {
        String[] types = {"Manager", "Developer"};
        String type = (String) JOptionPane.showInputDialog(null, "Выберите тип сотрудника:",
                "Добавление", JOptionPane.QUESTION_MESSAGE, null, types, types[0]);

        if (type == null) return;

        String name = JOptionPane.showInputDialog("Введите имя:");
        if (name == null || name.trim().isEmpty()) return;

        double salary = 0;
        while (true) {
            try {
                String salaryStr = JOptionPane.showInputDialog("Введите зарплату:");
                if (salaryStr == null) return;
                salary = Double.parseDouble(salaryStr);
                break;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Пожалуйста, введите числовое значение для зарплаты.", "Ошибка ввода", JOptionPane.ERROR_MESSAGE);
            }
        }

        if (type.equals("Manager")) {
            employees.add(new Manager(name, salary));
        } else {
            employees.add(new Developer(name, salary));
        }
        JOptionPane.showMessageDialog(null, "Сотрудник успешно добавлен!");
    }

    private static void showEmployees() {
        if (employees.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Список сотрудников пуст.");
            return;
        }

        StringBuilder sb = new StringBuilder("Список всех сотрудников:\n\n");
        for (Employee emp : employees) {
            sb.append(String.format("Тип: %s\n", emp.getClass().getSimpleName()));
            sb.append(String.format("Имя: %s\n", emp.getName()));
            sb.append(String.format("Зарплата: %.2f\n", emp.getSalary()));
            sb.append(String.format("Бонус: %.2f\n", emp.calculateBonus()));
            sb.append("--------------------\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString(), "Сотрудники", JOptionPane.INFORMATION_MESSAGE);
    }
}