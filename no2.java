import java.util.Scanner;


public class no2 {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {

            System.out.println("--- Fibonacci Series Generator ---");
            System.out.print("Enter the number of Fibonacci terms (N) to display: ");

            if (!scanner.hasNextInt()) {
                System.err.println("Invalid input. Please enter a positive integer.");
                return;
            }

            int N = scanner.nextInt();

            if (N <= 0) {
                System.out.println("The number of terms must be a positive integer.");
                return;
            }

            System.out.printf("\nFibonacci Series up to %d terms:\n", N);

            long t1 = 0;
            long t2 = 1;


            for (int i = 1; i <= N; ++i) {
                if (i == 1) {
                    System.out.print(t1);
                    continue;
                }

                System.out.print(", " + t1);

                long nextTerm = t1 + t2;

                t1 = t2;
                t2 = nextTerm;
            }

            System.out.println();

        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}