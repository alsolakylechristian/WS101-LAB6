import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.InputMismatchException;

/**
 * Represents a simple product with a name and price.
 */
class Product {
    private String name;
    private double price;

    /**
     * Constructor for the Product class.
     */
    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    // Getter for the price, required for the filter operation
    public double getPrice() {
        return price;
    }

    /**
     * Getter for the product name.
     */
    public String getName() {
        return name;
    }

    // toString method for easy printing
    @Override
    public String toString() {
        return name + " ($" + String.format("%.2f", price) + ")";
    }
}

/**
 * Main class to demonstrate filtering an ArrayList of Product objects using Streams,
 * and calculating statistics (count, total value) based on a user-defined price threshold.
 */
public class no6 {

    public static void main(String[] args) {
        // Setup: Create an ArrayList of Product objects
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1200.00));
        products.add(new Product("Keyboard", 75.50));
        products.add(new Product("Mouse", 25.99));
        products.add(new Product("Monitor", 350.75));
        products.add(new Product("Webcam", 49.99));
        products.add(new Product("Gaming Headset", 115.00));
        products.add(new Product("External SSD", 99.99));

        System.out.println("--- Product Catalog ---");
        for (Product p : products) {
            System.out.println("  - " + p);
        }
        System.out.println("-----------------------");

        double inputPriceThreshold = 0.0; // Temporary variable for input

        // Use Scanner to get the price threshold from the user
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("\nEnter the minimum price threshold to filter (e.g., 65.00): $");

            // Input validation loop
            while (true) {
                if (scanner.hasNextDouble()) {
                    inputPriceThreshold = scanner.nextDouble();
                    if (inputPriceThreshold >= 0) {
                        break;
                    } else {
                        System.out.print("Price must be positive. Enter a valid threshold: $");
                    }
                } else {
                    System.out.print("Invalid input. Please enter a numerical price: $");
                    scanner.next(); // Consume the invalid input
                }
            }

            final double finalPriceThreshold = inputPriceThreshold;

            System.out.printf("\nFiltering products with price > $%.2f...\n", finalPriceThreshold);


            // 1. Terminal Operation: count()
            long count = products.stream()
                    // Intermediate Operation: filter()
                    .filter(p -> p.getPrice() > finalPriceThreshold)
                    .count();

            // 2. Terminal Operation: mapToDouble() and sum() to calculate total value
            double totalValue = products.stream()
                    // Must filter again on the new stream
                    .filter(p -> p.getPrice() > finalPriceThreshold)
                    // Intermediate Operation: mapToDouble()
                    // Maps the Product objects to their double price values
                    .mapToDouble(Product::getPrice)
                    // Terminal Operation: sum()
                    // Calculates the sum of all prices in the resulting stream
                    .sum();


            // Print the total number of expensive products found
            System.out.println("\n-----------------------");
            System.out.printf("Total 'expensive' products found: %d\n", count);
            System.out.printf("Total value of these products: $%.2f\n", totalValue);
            System.out.println("-----------------------");

            // Optional: Show the filtered list elements as well
            System.out.println("List of products matching the criteria:");
            products.stream()
                    .filter(p -> p.getPrice() > finalPriceThreshold)
                    .forEach(p -> System.out.println("  -> " + p.getName()));

        } catch (InputMismatchException e) {
            System.err.println("Input error: Please ensure you enter a valid number.");
        } catch (Exception e) {
            System.err.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}