package Patterns;

public class Pattern17 {
    public static void main(String[] args) {
        int n = 9;

        for (int row = 1; row <= n; row++) {

            for (int col = 1; col <= n; col++) {
                if (row == 1 || row == n || row == (n / 2 + 1) || col == 1 || col == n || row == col
                        || row + col == n + 1) {
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
        }
    }

    // (1,1) (1,2) (1,3) (1,4) (1,5)
    // (2,1) (2,2) (2,3) (2,4) (2,5)
    // (3,1) (3,2) (3,3) (3,4) (3,5)
    // (4,1) (4,2) (4,3) (4,4) (4,5)
    // (5,1) (5,2) (5,3) (5,4) (5,5)

}
