package Patterns;

public class Pattern6 {
    public static void main(String[] args) {
        int n = 7;
        int stars = 2*n-1;
        int spaces = 0;

        for (int row = 1; row <= n; row++) {
            for (int sp = 1; sp <= spaces; sp++) { // for spaces
                System.out.print("   ");
            }
            for (int st = 1; st <= stars; st++) { // for Stars
                System.out.print(" * ");
            }
            System.out.println();
            stars = stars - 2;
            spaces = spaces + 1;
        }
    }
}
