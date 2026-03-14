package org.example.week5.Proj314;

import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {

        // Create a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first number: ");
        // Store the first input in a variable (using double for potential decimal results in division)
        double num1 = scanner.nextDouble();

        System.out.print("Enter the second number: ");
        // Store the second input in the second variable
        double num2 = scanner.nextDouble();

        // Close the scanner
        scanner.close();

        System.out.println(); // Add a newline for better formatting

        // Perform calculations directly within the print statements
        System.out.println("Sum: " + (num1 + num2));
        System.out.println("Difference: " + (num1 - num2));
        System.out.println("Product: " + (num1 * num2));

        // Handle division by zero to prevent runtime errors
        if (num2 != 0) {
            System.out.println("Division: " + (num1 / num2));
        } else {
            System.out.println("Division: Undefined (cannot divide by zero)");
        }
    }
}

