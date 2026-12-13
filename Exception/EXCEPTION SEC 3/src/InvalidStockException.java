import java.util.Scanner;

// Create custom exception class
public class InvalidStockException extends Exception {

    // Constructor to receive error message
    public InvalidStockException(String message) {

        super(message);
    }
}