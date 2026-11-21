package Loop;

public class Power {
    public static void main(String[] args) {
        // Write a program to find the power of a number

        // int n = 3;
        // int x = 5;
        // int res = 1;
        // // 3^5
        // for (int i = 1; i <= x; i++) {
        // res = res * n;
        // }
        // System.out.println(res);

        int n = 3;
        int x = 4;
        int y = 1;

        for (int i = 1; i <= x / 2; i++) {
            y = y * n;
        }

        if (x % 2 == 0) {
            System.out.println(y * y);
        }else{
            System.out.println(y*y*n);
        }

    }
}
