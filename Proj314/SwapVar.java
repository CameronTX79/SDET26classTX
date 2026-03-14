package org.example.week5.Proj314;

public class SwapVar {
    public static void main(String[] args) {
        // Declare and initialize two integer variables
        int a = 50;
        int b = 20;

        System.out.println("Before swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // Swap the variables using a temporary variable
        int temp = a;
        a = b;
        b = temp;

        System.out.println("\nAfter swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}
