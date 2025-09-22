package pz1_lb1;

import java.util.Arrays;
import java.util.Scanner;

public class BubbleSort {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть розмір масиву: ");
        int n = scanner.nextInt();

        int[] arr = new int[n];
        System.out.println("Введіть " + n + " елементів масиву:");
        for (int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }

        // Сортування бульбашкою
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("Відсортований масив: " + Arrays.toString(arr));
    }
}
