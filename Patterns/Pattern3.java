package Patterns;

public class Pattern3 {
    public static void main(String[] args) {
        int n = 5;

        for (int row = 1; row <= n; row++) {
            for (int sp = 1; sp <= (n - row); sp++) { // for spaces
                System.out.print("   ");
            }
            for (int st = 1; st <= row; st++) { // for Stars
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
}
