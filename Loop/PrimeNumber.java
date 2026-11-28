package Loop;

public class PrimeNumber {
    public static void main(String[] args) {
        // Write a program that asks the user to enter a number and then checks whether
        // it is a prime number using a loop.

        int n = 6;

        boolean isPrime = true;

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }

        if (isPrime == true) {
            System.out.println("Prime ");
        } else {
            System.out.println("Not Prime");
        }

        // int n = 7;
        // int m = 20;

        // for (int j = n; j <= m; j++) {
        // int ele = j;

        // boolean isPrime = true;

        // for (int i = 2; i < ele; i++) {
        // if (ele % i == 0) {
        // isPrime = false;
        // break;
        // }
        // }

        // if (isPrime == true) {
        // System.out.println(ele);
        // }

        // }

    }
}
