package Loop;

public class Practise {
    public static void main(String[] args) {

        // for (int i = 1; i <= 3; i++) {
        // System.out.println(i);
        // // }

        // for (int i = 0; i <= 10; i+=2 ) {
        // System.out.println(i);
        // }

        // Factorial --

        int fact = 1;
        int n = 5;

        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }

        System.out.println(fact);

        int n = 7;
        int ft = 0;
        int st = 1;
        for (int i = 1; i <= n; i++) {
            System.out.println(ft);
            int tt = ft + st;

        }
    }

}
