package Loop;

public class WhileLoopBasics {
    public static void main(String[] args) {
        // int n = 10;

        // int i = 1;

        // while (i <= n) {
        // System.out.println(i);
        // i++;
        // }

        // 1-n odd numbers

        // int n = 4;

        // int i = 1;

        // while (i <= n) {
        // System.out.println(i);
        // i += 2;
        // }

        // Factorial

        // int n = 5;

        // int i = 1;
        // int fact = 1;

        // while (i <= n) {
        // fact = fact * i;
        // i++;
        // }

        // System.out.println(fact);

        // Count number of digits

        // int n = 987654;

        // int count = 0;

        // while (n > 0) {
        // count++;
        // n = n / 10;
        // }

        // System.out.println(count);

        // Sum of digits

        // int n = 98765;

        // int sum = 0;

        // while (n > 0) {
        // int lastDigit = n % 10;
        // sum = sum + lastDigit;
        // n = n / 10;
        // }

        // System.out.println(sum);

        // Reverse a Number

        int n = 98765;

        int revNum = 0;

        while (n > 0) {
            int lastDigit = n % 10;
            revNum = revNum * 10 + lastDigit;
            n = n / 10;
        }

        System.out.println(revNum);

    }
}
