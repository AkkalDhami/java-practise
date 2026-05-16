public class SolidPyramid {

    public static void main(String[] args) {
        int n = 5;

        for (int r = 1; r <= n; r++) {

            for (int c = 1; c <= n - r; c++) {
                System.err.print("  ");
            }

            for (int c = 1; c <= 2 * r - 1; c++) {
                System.err.print("* ");
            }

            System.err.println();
        }
    }
}
