//? Write a function to find if a number is a palindrome or not. Take number as parameter.

import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int a = in.nextInt();
        if (isPalindrome(a)) {
            System.out.println(a + " is a palindrome number.");
        } else {
            System.out.println(a + " is not a palindrome number.");
        }
    }

    static boolean isPalindrome(int n) {
        int org = n;
        int sum = 0;
        while (n != 0) {
            int rem = n % 10;
            n /= 10;
            sum = sum * 10 + rem;
        }

        return org == sum;
    }
}
