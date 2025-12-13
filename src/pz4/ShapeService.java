package Practical_4;

public class ShapeService {
    private Shape shape;

    public ShapeService(Shape shape) {
        this.shape = shape;
    }

    public void printInfo() {
        System.out.println("Фігура: " + shape);
        System.out.println("Площа: " + shape.getArea());
        System.out.println("Периметр: " + shape.getPerimeter());
    }
}
