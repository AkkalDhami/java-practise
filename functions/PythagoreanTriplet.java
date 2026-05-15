import java.util.Scanner;

public class PythagoreanTriplet {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();

        if (isTriplet(a, b, c)) {
            System.out.println("Pythagorean triplet");
        } else {
            System.out.println("Not Pythagorean triplet");
        }

        in.close();
    }

    static boolean isTriplet(int a, int b, int c) {

        int max = Math.max(a, Math.max(b, c));

        if (max == a) {
            return b * b + c * c == a * a;
        } else if (max == b) {
            return a * a + c * c == b * b;
        } else {
            return a * a + b * b == c * c;
        }
    }
}