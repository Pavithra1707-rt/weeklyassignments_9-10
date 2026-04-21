import java.util.Scanner;

public class StringMethodsDemo {

    public static void processString(String input) {
        System.out.println("Uppercase: " + input.toUpperCase());
        System.out.println("Lowercase: " + input.toLowerCase());
        System.out.println("Reversed: " + new StringBuilder(input).reverse());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter text: ");
        String input = scanner.nextLine();

        processString(input);
    }
}