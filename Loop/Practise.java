package Loop;

public class Practise {
    public static void main(String[] args) {

        // For Loop

        // int n = 4 ;

        // for(int i=1 ; i<=n ; i++ ){
        // System.out.println(i);
        // }

        // 0 - n Even numbers

        // int n = 10;

        // for (int i = 0; i <= n; i++) {
        // if (i % 2 == 0) {
        // System.out.println(i);
        // }
        // }

        // int n = 10;

        // for (int i = 0; i <= n; i += 2) {
        // System.out.println(i);
        // }

        // int n = 7;

        // int sum = 0;

        // for (int i = 1; i <= n; i++) {
        // sum = sum + i;
        // }

        // System.out.println(sum);
        // Factorial

        // int n = 5;
        // int fact = 1;
        // for (int i = 1; i <= n; i++) {
        // fact = fact * i;
        // }
        // System.out.println(fact);

        // Fibbonacci

        // int n = 7;

        // int ft = 0;
        // int st = 1;

        // for (int i = 1; i <= n; i++) {
        // System.out.println(ft);
        // int tt = ft + st;
        // ft = st;
        // st = tt;
        // }

        // Prime

        // int n = 7;

        // boolean isPrime = true;

        // for (int i = 2; i <= n - 1; i++) {
        // if (n % i == 0) {
        // isPrime = false;
        // break;
        // }
        // }

        // if (isPrime == true ) {
        // System.out.println("Prime");
        // } else {
        // System.out.println("Not Prime");
        // }

        int n = 7;
        int m = 20;

        for (int i = n; i <= m; i++) {
            int ele = i;
            boolean isPrime = true;

            for (int j = 2; j <= ele - 1; j++) {
                if (ele % j == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime == true) {
                System.out.println(ele);
            }
        }

    }

}
