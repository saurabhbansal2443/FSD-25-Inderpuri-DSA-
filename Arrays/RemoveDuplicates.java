package Arrays;

import java.util.*;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = { 1, 1, 2, 2, 2, 3, 3, 4, 5, 6, 6, 7 };

        // Way2

        int start = 0;
        int end = 1;

        while (end < arr.length) {
            if (arr[start] != arr[end]) {
                start++;
                arr[start] = arr[end];
            }
            end++;
        }

        System.out.println(Arrays.toString(arr));6

        // Way1

        // int[] res = new int[arr.length];

        // res[0] = arr[0];

        // int idx = 0;

        // for (int i = 1; i < arr.length; i++) {
        // if (res[idx] != arr[i]) {
        // idx++;
        // res[idx] = arr[i];

        // }
        // }

        // System.out.println(Arrays.toString(res));

    }
}
