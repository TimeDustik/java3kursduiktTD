package lb2;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Лабораторна робота №2 — бібліотека");
        boolean running = true;
        while (running) {
            System.out.println("\nОберіть дію:");
            System.out.println("1 — Додати книгу");
            System.out.println("2 — Показати всі книги");
            System.out.println("3 — Знайти книги за роком (>)");
            System.out.println("4 — Знайти книги за автором");
            System.out.println("5 — Знайти книги за назвою (довжина > певного значення)");
            System.out.println("0 — Вийти");

            System.out.print("Ваша дія: ");
            String action = scanner.nextLine().trim();

            switch(action) {
                case "1":
                    System.out.print("Назва: ");
                    String title = scanner.nextLine().trim();
                    System.out.print("Автор: ");
                    String author = scanner.nextLine().trim();
                    System.out.print("Рік: ");
                    int year;
                    try {
                        year = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Невірний формат року. Спробуйте ще раз.");
                        break;
                    }
                    Book book = new Book(title, author, year);
                    library.addBook(book);
                    System.out.println("Книга додана.");
                    break;

                case "2":
                    List<Book> all = library.getAllBooks();
                    if (all.isEmpty()) {
                        System.out.println("Немає жодної книги.");
                    } else {
                        System.out.println("Усі книги:");
                        all.forEach(System.out::println);
                    }
                    break;

                case "3":
                    System.out.print("Введіть мінімальний рік: ");
                    int minYear;
                    try {
                        minYear = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Невірний формат року.");
                        break;
                    }
                    List<Book> afterYear = library.findBooks(b -> b.getYear() > minYear);
                    printFound(afterYear);
                    break;

                case "4":
                    System.out.print("Ім’я автора: ");
                    String auth = scanner.nextLine().trim();
                    List<Book> byAuthor = library.findBooks(b -> b.getAuthor().equalsIgnoreCase(auth));
                    printFound(byAuthor);
                    break;

                case "5":
                    System.out.print("Введіть мінімальну довжину назви: ");
                    int len;
                    try {
                        len = Integer.parseInt(scanner.nextLine().trim());
                    } catch (NumberFormatException e) {
                        System.out.println("Невірний формат числа.");
                        break;
                    }
                    List<Book> byTitleLen = library.findBooks(b -> b.getTitle().length() > len);
                    printFound(byTitleLen);
                    break;

                case "0":
                    running = false;
                    break;

                default:
                    System.out.println("Невірна дія. Спробуйте ще раз.");
            }
        }

        System.out.println("Програма завершена.");
        scanner.close();
    }

    private static void printFound(List<Book> books) {
        if (books.isEmpty()) {
            System.out.println("Нічого не знайдено.");
        } else {
            System.out.println("Знайдені книги:");
            books.forEach(System.out::println);
        }
    }
}
