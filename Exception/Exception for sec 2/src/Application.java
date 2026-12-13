import java.util.Scanner;

public class Application {

    // Employee Performance Method
    public static void employeePerformance(int n)
            throws InvalidWorkingHoursException {

        try {

            Scanner sc = new Scanner(System.in);

            int arr[] = new int[n];

            int sum = 0;

            // Take monthly working hours
            for (int i = 0; i < n; i++) {

                System.out.print("Enter working hours: ");

                arr[i] = sc.nextInt();

                // Check hours greater than 240
                if (arr[i] > 240) {
                    throw new InvalidWorkingHoursException(
                            "Working hours cannot exceed 240!"
                    );
                }

                // Check hours below 0
                if (arr[i] < 0) {
                    throw new InvalidWorkingHoursException(
                            "Working hours cannot be negative!"
                    );
                }

                sum = sum + arr[i];
            }

            // Check array index
            System.out.print("Enter array index: ");
            int index = sc.nextInt();

            System.out.println("Selected Hours: " + arr[index]);

            // Calculate average
            int average = sum / n;

            System.out.println("Average Working Hours: " + average);

        }

        // Negative Array Size Exception
        catch (NegativeArraySizeException e) {
            System.out.println("Negative Array Size: " + e.getMessage());
        }

        // Array Index Exception
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid Array Index: " + e.getMessage());
        }

        // Arithmetic Exception
        catch (ArithmeticException e) {
            System.out.println("Division By Zero: " + e.getMessage());
        }
    }

    // Main Method
    public static void main(String[] args) {

        try {

            Scanner sc = new Scanner(System.in);

            System.out.print("Enter total employees: ");

            int n = sc.nextInt();

            // Call employee performance method
            employeePerformance(n);

        }

        // Handle Custom Exception
        catch (InvalidWorkingHoursException e) {

            System.out.println("Custom Exception: " + e.getMessage());
        }
    }
}