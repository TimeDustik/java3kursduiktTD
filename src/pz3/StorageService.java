package pz3;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StorageService {

    private static final String FILE_NAME = "employees.dat";

    public void saveEmployees(List<Employee> employees) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(employees);
            System.out.println("Данні успішно збережені.");
        } catch (IOException e) {
            System.err.println("Помилка при збереженні даних: " + e.getMessage());
        }
    }

    public List<Employee> loadEmployees() {
        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
                return (List<Employee>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Помилка при завантаженні даних: " + e.getMessage());
            }
        }
        return new ArrayList<>();
    }
}