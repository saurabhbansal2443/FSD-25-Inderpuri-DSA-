package Patterns;

public class Pattern13 {
    public static void main(String[] args) {
        int n = 7;
        int stars = 1;
        int spaces = n / 2;

        for (int row = 1; row <= n; row++) {
            for (int sp = 1; sp <= spaces; sp++) {
                System.out.print("   ");
            }
            for (int st = 1; st <= stars; st++) {
                if (st == 1 || st == stars) {
                    System.out.print(" * ");
                } else {
                    System.out.print("   ");
                }
            }
            System.out.println();
            if (row < n / 2 + 1) {
                stars += 2;
                spaces -= 1;
            } else {
                stars -= 2;
                spaces += 1;
            }
        }
    }

}
