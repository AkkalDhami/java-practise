package functions;

//? Write a program to print the circumference and area of a circle of radius entered by user by defining your own method.

import java.util.Scanner;

public class AreaCircumOfCircle {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter the radius: ");
        double r = in.nextDouble();

        System.out.printf("Area of circle: %.2f%n", area(r));
        System.out.printf("Circumference of circle: %.2f%n", circum(r));

        in.close();
    }

    static double area(double r) {
        return Math.PI * r * r;
    }

    static double circum(double r) {
        return 2 * Math.PI * r;
    }
}