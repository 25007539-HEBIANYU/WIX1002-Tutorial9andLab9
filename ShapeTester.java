import java.util.Scanner;

public class ShapeTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Rectangle rectangle = new Rectangle();
        rectangle.input(scanner);
        rectangle.compute();
        rectangle.display();
        System.out.println();

        Square square = new Square();
        square.input(scanner);
        square.compute();
        square.display();
        System.out.println();

        Circle circle = new Circle();
        circle.input(scanner);
        circle.compute();
        circle.display();
    }
}
