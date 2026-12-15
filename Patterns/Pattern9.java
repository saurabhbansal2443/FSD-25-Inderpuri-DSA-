package Patterns;

public class Pattern9 {

    public static void main(String[] args) {
        int n = 7;
        int stars = 1;
        int spaces = 2 * n - 3;
        for (int row = 1; row <= 2 * n - 1; row++) {
            for (int st = 1; st <= stars; st++) {
                System.out.print(" * ");
            }
            for (int sp = 1; sp <= spaces; sp++) {
                System.out.print("   ");
            }
            for (int st = 1; st <= stars; st++) {
                if (row == n && st == n) {
                    continue;
                }
                System.out.print(" * ");
            }
            System.out.println();

            if (row < n) {
                spaces -= 2;
                stars += 1;
            } else {
                spaces += 2;
                stars -= 1;
            }
        }
    }

}
