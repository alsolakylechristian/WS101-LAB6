import java.util.Scanner;

/**
 * Checks if a user-input string is a palindrome (reads the same forwards and backwards).
 * The check is case-insensitive and ignores non-alphanumeric characters.
 */
public class no4 {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("--- Palindrome Checker ---");
            System.out.print("Enter a string to check: ");

            String input = scanner.nextLine();

            if (isPalindrome(input)) {
                System.out.printf("\nSuccess! The string \"%s\" IS a palindrome.\n", input);
            } else {
                System.out.printf("\nFailure. The string \"%s\" is NOT a palindrome.\n", input);
            }

        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }


    public static boolean isPalindrome(String str) {
        if (str == null || str.isEmpty()) {
            return true;
        }

        String cleanedStr = str.toLowerCase().replaceAll("[^a-z0-9]", "");

        int left = 0;
        int right = cleanedStr.length() - 1;

        while (left < right) {
            if (cleanedStr.charAt(left) != cleanedStr.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}