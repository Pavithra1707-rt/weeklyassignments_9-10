import java.util.Scanner;

public class StringInputDemo {

    public static String getUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        return scanner.nextLine();
    }

    public static void displayDetails(String input) {
        System.out.println("You entered: " + input);
        System.out.println("Length: " + input.length());
    }

    public static void main(String[] args) {
        String userInput = getUserInput();
        displayDetails(userInput);
    }
}