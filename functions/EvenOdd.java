//? Define a program to find out whether a given number is even or odd.

import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        Integer a = in.nextInt();
        if (isEven(a)) {
            System.out.println(a + " is even number.");
        } else {
            System.out.println(a + " is odd number.");
        }
    }

    static boolean isEven(int n) {
        return n % 2 == 0;
    }
}
