import java.util.Scanner;

public class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle() {
        super("Rectangle");
    }

    public void input(Scanner scanner) {
        System.out.print("Enter length of rectangle: ");
        length = scanner.nextDouble();
        System.out.print("Enter width of rectangle: ");
        width = scanner.nextDouble();
    }

    public void compute() {
        perimeter = 2 * (length + width);
        area = length * width;
    }
}
