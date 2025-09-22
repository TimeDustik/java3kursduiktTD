package pz1_lb1;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть перше число: ");
        double num1 = scanner.nextDouble();

        System.out.print("Введіть операцію (+, -, *, /): ");
        char op = scanner.next().charAt(0);

        System.out.print("Введіть друге число: ");
        double num2 = scanner.nextDouble();

        double result;

        switch (op) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/':
                if (num2 != 0) result = num1 / num2;
                else {
                    System.out.println("Помилка: ділення на нуль!");
                    return;
                }
                break;
            default:
                System.out.println("Невірна операція!");
                return;
        }

        System.out.println("Результат: " + result);
    }
}
