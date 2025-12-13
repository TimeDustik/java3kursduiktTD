package Laboratory_3;

public class Main {
    public static void main(String[] args) {
        Rectangle rect = new Rectangle();
        rect.setWidth(5);
        rect.setHeight(10);

        System.out.println("Перевірка Rectangle:");
        calculateAndCheck(rect);

        Rectangle square = new Square();
        square.setWidth(5);
        square.setHeight(10);

        System.out.println("\nПеревірка Square як Rectangle:");
        calculateAndCheck(square);
    }

    public static void calculateAndCheck(Rectangle r) {
        r.setWidth(5);
        r.setHeight(10);
        System.out.println("Об’єкт: " + r);
        System.out.println("Очікувана площа = 50, фактична площа = " + r.getArea());
    }
}