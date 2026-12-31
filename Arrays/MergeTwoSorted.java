package Arrays;

import java.util.*;

public class MergeTwoSorted {
    public static void main(String[] args) {
        int[] arr1 = { 1, 3, 4, 5, 7, 9, 11, 13 };
        int[] arr2 = { 2, 3, 6, 10, 11 };

        int length1 = arr1.length;
        int length2 = arr2.length;

        int resLength = length1 + length2;

        int[] res = new int[resLength];

        int p1 = 0;
        int p2 = 0;
        int r1 = 0;

        while (r1 < resLength) {
            int ele1 = p1 < length1 ? arr1[p1] : Integer.MAX_VALUE;
            int ele2 = p2 < length2 ? arr2[p2] : Integer.MAX_VALUE;

            if (ele1 < ele2) {
                res[r1] = ele1;
                p1++;
            } else {
                res[r1] = ele2;
                p2++;
            }
            r1++;

        }

        System.out.println(Arrays.toString(res));
    }
}
