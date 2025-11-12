import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Reads 5 numbers from the user, stores them in an array,
 * then calculates and displays their sum and average.
 */
public class no3 {

    public static void main(String[] args) {
        final int ARRAY_SIZE = 5;
        double[] numbers = new double[ARRAY_SIZE];

        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("--- Array Statistics Calculator ---");
            System.out.println("Please enter " + ARRAY_SIZE + " numbers:");

            for (int i = 0; i < ARRAY_SIZE; i++) {
                boolean valid = false;
                while (!valid) {
                    System.out.print("Enter number " + (i + 1) + ": ");

                    try {
                        if (scanner.hasNextDouble()) {
                            numbers[i] = scanner.nextDouble();
                            valid = true;
                        } else {
                            System.out.println("Invalid input. Please enter a valid number.");
                            scanner.next();
                        }
                    } catch (InputMismatchException e) {
                        System.err.println("Input format error. Please try again.");
                        scanner.next();
                    }
                }
            }

            double totalSum = 0;
            for (double number : numbers) {
                totalSum += number;
            }

            double average = totalSum / (double) ARRAY_SIZE;

            System.out.println("\n--- Results ---");
            System.out.print("Input Array: [");
            for (int i = 0; i < ARRAY_SIZE; i++) {
                System.out.print(numbers[i] + (i < ARRAY_SIZE - 1 ? ", " : ""));
            }
            System.out.println("]");

            System.out.printf("Sum: %.2f\n", totalSum);

            System.out.printf("Average: %.2f\n", average);

        } catch (Exception e) {
            System.err.println("An unexpected error occurred during execution: " + e.getMessage());
        }
    }
}