import java.util.Scanner;

public class ExceptionDemo {

    public static void divideNumbers() {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter numerator: ");
            int a = scanner.nextInt();

            System.out.print("Enter denominator: ");
            int b = scanner.nextInt();

            int result = a / b;
            System.out.println("Result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");

        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    public static void main(String[] args) {
        divideNumbers();
    }
}