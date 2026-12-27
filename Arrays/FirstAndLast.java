package Arrays;

public class FirstAndLast {
    public static void main(String[] args) {
        int[] arr = { 1, 4, 2, 9, 2, 5, 6, 8, 2, 0 };
        int k = 2;
        int fo = -1;
        int lo = -1;
        boolean flag = true;

        // Way 2

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == k) {
                if (flag) {
                    fo = i;
                    flag = false;
                }
                lo = i;
            }
        }

        // Way 1

        // for (int i = 0; i < arr.length; i++) {
        // if (arr[i] == k) {
        // fo = i;
        // break;
        // }
        // }
        // for (int i = arr.length - 1; i >= 0; i--) {
        // if (arr[i] == k) {
        // lo = i;
        // break;
        // }
        // }

        System.out.println(fo + " , " + lo);
    }
}
