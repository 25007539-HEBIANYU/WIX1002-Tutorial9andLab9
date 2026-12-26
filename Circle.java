import java.util.Scanner;

public class Circle extends Shape {
    private double diameter;

    public Circle() {
        super("Circle");
    }

    public void input(Scanner scanner) {
        System.out.print("Enter diameter of circle: ");
        diameter = scanner.nextDouble();
    }

    public void compute() {
        double radius = diameter / 2;
        perimeter = Math.PI * diameter;
        area = Math.PI * radius * radius;
    }
}
