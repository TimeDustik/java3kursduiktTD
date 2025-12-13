package Practical_4;

public class Main {
    public static void main(String[] args) {
        Shape circle = new Circle(5);
        Shape rectangle = new Rectangle(4, 6);

        ShapeService circleService = new ShapeService(circle);
        ShapeService rectangleService = new ShapeService(rectangle);

        circleService.printInfo();
        System.out.println();
        rectangleService.printInfo();
    }
}
