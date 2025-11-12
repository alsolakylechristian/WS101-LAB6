import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Scanner;

public class no1 {

    public static void main(String[] args) {

        System.out.println("--- Section 1: Using java.util.Scanner ---");

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Please enter your name (via Scanner): ");
            String nameScanner = scanner.nextLine();

            int ageScanner = 0;
            while (true) {
                System.out.print("Please enter your age (via Scanner): ");
                if (scanner.hasNextInt()) {
                    ageScanner = scanner.nextInt();
                    scanner.nextLine();
                    break;
                } else {
                    System.out.println("Invalid input. Please enter a number for age.");
                    scanner.nextLine();
                }
            }

            System.out.printf("\n[Scanner Greeting] Hello, %s! At age %d, you're just getting started.\n",
                    nameScanner, ageScanner);
        }
        catch (Exception e) {
            System.err.println("An error occurred during Scanner input: " + e.getMessage());
        }


        System.out.println("\n--- Section 2: Using java.io.BufferedReader ---");

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(System.in))) {

            System.out.print("Please enter your name (via BufferedReader): ");
            String nameReader = reader.readLine();

            System.out.print("Please enter your age (via BufferedReader): ");
            String ageString = reader.readLine();

            int ageReader = Integer.parseInt(ageString);

            System.out.printf("\n[BufferedReader Greeting] Greetings, %s! We've noted your age of %d.\n",
                    nameReader, ageReader);

        } catch (IOException e) {
            System.err.println("An IO error occurred (e.g., interrupted input): " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Invalid age format entered.");
        }
    }
}