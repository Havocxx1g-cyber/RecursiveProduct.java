import java.util.Scanner;

public class RecursiveProduct {

    // Recursive method to calculate product
    public static int findProduct(int[] numbers, int index) {
        // Base case: if we've reached the last number
        if (index == numbers.length - 1) {
            return numbers[index];
        }

        // Recursive case
        return numbers[index] * findProduct(numbers, index + 1);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];

        System.out.println("Enter five numbers:");

        // Collect user input
        for (int i = 0; i < 5; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }

        // Call recursive function
        int product = findProduct(numbers, 0);

        // Output result
        System.out.println("The product of the five numbers is: " + product);

        scanner.close();
    }
}