package Patterns;

public class Pattern10 {
    public static void main(String[] args) {
        int n = 7;
        int stars = 1;

        for (int row = 1; row <= 2 * n - 1; row++) {
            for (int st = 1; st <= stars; st++) {
                System.out.print(" * ");
            }
            System.out.println();
            if (row < n) {
                stars += 1;
            } else {
                stars -= 1;
            }
        }
    }

}
