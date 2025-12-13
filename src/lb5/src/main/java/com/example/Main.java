package com.example;

public class Main {
    public static void main(String[] args) {
        UserRegistrationService service = new UserRegistrationService();

        try {
            //Користувач
            service.registerUser("user@example.com", "strongPass123");

            // Помилка в email
            service.registerUser("userexample.com", "strongPass123");

            // Слабкий пароль
            service.registerUser("test@example.com", "123");
        } catch (InvalidEmailException e) {
            System.out.println("Помилка email: " + e.getMessage());
        } catch (WeakPasswordException e) {
            System.out.println("Помилка пароля: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Невідома помилка: " + e.getMessage());
        }
    }
}
