package Arrays;

public class Reverse {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5, 6 };

        int length = arr.length;

        // Way 2

        int st = 0;
        int end = length - 1;

        while (st < end) {
            int k = arr[st];
            arr[st] = arr[end];
            arr[end] = k;
            st++;
            end--;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ", ");
        }

        // Way 1

        // int[] res = new int[length];

        // for (int i = length - 1; i >= 0; i--) {
        // res[length - 1 - i] = arr[i];
        // }

        // for (int i = 0; i < res.length; i++) {
        // System.out.print(res[i] + ", " );
        // }

    }
}
