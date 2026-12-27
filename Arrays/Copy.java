package Arrays;

import java.util.*;

public class Copy {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };

        int[] res = new int[arr.length];

        for (int i = 0; i < res.length; i++) {
            res[i] = arr[i];
        }
        System.out.println(Arrays.toString(res));
    }
}
