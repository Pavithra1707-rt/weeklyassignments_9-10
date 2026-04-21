public class StringArrayDemo {

    public static void displayFruits(String[] fruits) {
        for (int i = 0; i < fruits.length; i++) {
            System.out.println("Fruit " + (i + 1) + ": " + fruits[i]);
        }
    }

    public static void main(String[] args) {
        String[] fruits = {"Apple", "Banana", "Mango"};
        displayFruits(fruits);
    }
}