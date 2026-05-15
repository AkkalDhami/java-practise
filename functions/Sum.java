//? Write a program to print the sum of two numbers entered by user by defining your own method.

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = in.nextInt();
        System.out.print("Enter second number: ");
        int b = in.nextInt();
        System.out.println("The sum is: " + sum(a, b));
    }
    
    static int sum(int a, int b) {
        return a + b;
    }
}
