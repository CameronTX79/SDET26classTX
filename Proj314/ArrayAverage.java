package org.example.week5.Proj314;

public class ArrayAverage {
    public static void main(String[] args) {
        //Create an array of five integer values. After the array is created, use a loop to calculate and
        //print the average of all the elements.

        // 1. Create an array of five integer values
        int[] numbers = {10, 20, 30, 40, 50};

        // Variable to store the sum of the elements
        int sum = 0;

        // 2. Use a loop to calculate the sum of all elements
        for (int number : numbers) {
            sum += number;
        }

        // 3. Calculate the average (make sure to use double for accurate division)
        double average = (double) sum / numbers.length;

        // 4. Print the average
        System.out.println("The array elements are: ");
        for (int number : numbers) {
            System.out.print(number + " ");
        }
        System.out.println("\n"); // New line for formatting
        System.out.println("Sum of elements: " + sum);
        System.out.println("Number of elements: " + numbers.length);
        System.out.println("The average of the array elements is: " + average);
    }
}
