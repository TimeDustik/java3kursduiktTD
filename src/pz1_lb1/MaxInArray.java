package pz1_lb1;

import java.util.Scanner;

public class MaxInArray {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть розмір масиву: ");
        int size = scanner.nextInt();

        int[] numbers = new int[size];
        System.out.println("Введіть " + size + " елементів масиву:");
        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) max = num;
        }

        System.out.println("Максимальний елемент: " + max);
    }
}
