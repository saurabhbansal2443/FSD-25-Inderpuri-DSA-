package Patterns;

public class Pattern8 {

    public static void main(String[] args) {
        int n = 7;
        int spaces = 2 * n - 3;

        for (int row = 1; row <= n; row++) {
            for (int st = 1; st <= row; st++) {
                System.out.print(" * ");
            }
            for (int sp = 1; sp <= spaces; sp++) {
                System.out.print("   ");
            }
            for (int st = 1; st <= row; st++) {
                if (row == n && st == n) {
                    continue;
                }
                System.out.print(" * ");
            }
            System.out.println();
            spaces -= 2;
        }
    }

}
