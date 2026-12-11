package Patterns;

public class Pattern5 {
    public static void main(String[] args) {
        int n = 5;
        int stars = 1;
        int spaces = n - 1;

        for (int row = 1; row <= n; row++) {
            for (int sp = 1; sp <= spaces; sp++) { // for spaces
                System.out.print("   ");
            }
            for (int st = 1; st <= stars; st++) { // for Stars
                System.out.print(" * ");
            }
            System.out.println();
            stars = stars + 2;
            spaces = spaces - 1;
        }
    }
}
