package Patterns;

public class Pattern16 {
    public static void main(String[] args) {
        int n = 7;

        for (int row = 1; row <= n; row++) {
            int p = row;
            int diff = n - 1;
            for (int st = 1; st <= row; st++) {
                System.out.print(" " + p + " ");
                p = p + diff;
                diff--;
            }
            System.out.println();
        }
    }

}
