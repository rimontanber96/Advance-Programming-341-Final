import java.util.Scanner; // Import Scanner class

public class Application {

    // Inventory method with custom exception
    public static void inventory(int n) throws InvalidStockException {

        try {

            Scanner sc = new Scanner(System.in); // Create Scanner object

            int arr[] = new int[n]; // Create integer array

            int sum = 0; // Store total quantity

            // Take quantity of each product
            for (int i = 0; i < n; i++) {

                System.out.print("Enter product quantity: ");

                arr[i] = sc.nextInt(); // Take product quantity

                // Check quantity greater than 500
                if (arr[i] > 500) {
                    throw new InvalidStockException("Quantity cannot exceed 500!....");
                }

                // Check quantity below 0
                if (arr[i] < 0) {
                    throw new InvalidStockException("Quantity cannot be negative!");
                }

                sum = sum + arr[i]; // Calculate total quantity
            }

            // Check division by zero
            if (n == 0) {
                throw new ArithmeticException("Cannot divide by zero!");
            }

            // Calculate average quantity
            double average = (double) sum / n;

            System.out.println("Average Quantity: " + average);

        }

        // Handle JRE generated exceptions using multi-catch
        catch (NegativeArraySizeException |
               ArrayIndexOutOfBoundsException |
               ArithmeticException e) {

            System.out.println("JRE Exception: " + e.getMessage());
        }
    }

    // Main method
    public static void main(String[] args) {

        try {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter total number of products: ");

            int n = sc.nextInt(); // Take total product number

            inventory(n); // Call inventory method

        }

        // Handle custom exception
        catch (InvalidStockException e) {

            System.out.println("Custom Exception:..." + e.getMessage());
        }
    }
}