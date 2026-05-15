//? Define a method to find out if a number is prime or not.

import java.util.Scanner;

public class PrimeNums {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a 1st no: ");
        int a = in.nextInt();
        
        System.out.print("Enter a 2nd no: ");
        int b = in.nextInt();

        System.out.println("Prime numbers between " + a + " and " + b + " are: ");
        for (int i = (a > 2 ? a : 2); i <= b; i++) {
            if (isPrime(i)) {
                System.out.print(i + " ");
            }
        }
    }

    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n == 2) {
            return true;
        }
        if (n % 2 == 0) {
            return false;
        }
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
