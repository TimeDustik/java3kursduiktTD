package com.example;

public class UserRegistrationService {

    public void registerUser(String email, String password) 
            throws InvalidEmailException, WeakPasswordException {

        if (email == null || !email.contains("@")) {
            throw new InvalidEmailException("Некоректний email: " + email);
        }

        if (password == null || password.length() < 6) {
            throw new WeakPasswordException("Слабкий пароль (мінімум 6 символів)");
        }

        System.out.println("Користувач зареєстрований: " + email);
    }
}
