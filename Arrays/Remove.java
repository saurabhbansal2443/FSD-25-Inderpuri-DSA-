package Arrays;

import java.util.*;

public class Remove {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int k = 5;
        boolean flag = false;

        for (int i = 0; i < arr.length - 1; i++) {
            if (flag || arr[i] == k) {
                arr[i] = arr[i + 1];
                flag = true;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
