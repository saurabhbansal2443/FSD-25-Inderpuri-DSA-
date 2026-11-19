package Loop;

public class Factorial {
    public static void main(String[] args) {
        // You are given a number find the factorial of that number

        int n = 5;

        // int ans = 1;

        // for (int i = 1; i <= n; i++) {
        // ans = ans * i;
        // }

        // System.out.println(ans);

        // int ans = 0;

        // for (int i = 0; i <= n; i++) {
        // ans += i;
        // }

        int ans = (n * (n + 1)) / 2;

        System.out.println(ans);

    }
}
