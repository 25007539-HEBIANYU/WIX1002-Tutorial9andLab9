import java.util.Scanner;

public class Square extends Shape {
    private double side;

    public Square() {
        super("Square");
    }

    public void input(Scanner scanner) {
        System.out.print("Enter side length of square: ");
        side = scanner.nextDouble();
    }

    public void compute() {
        perimeter = 4 * side;
        area = side * side;
    }
}
