package Arrays;

public class MergeTwoArray {
    public static void main(String[] args) {
        int[] arr1 = { 1, 2, 3, 4, 5 };
        int[] arr2 = { 4, 6, 9 };

        int length1 = arr1.length;
        int length2 = arr2.length;

        int[] res = new int[length1 + length2];

        // Way 2

        for (int i = 0; i < length1 + length2; i++) {
            if (i < length1) {
                res[i] = arr1[i];
            } else {
                res[i] = arr2[i - length1];
            }
        }

        // Way 1

        // int index = 0;

        // for (int i = 0; i < length1; i++) {
        // res[index] = arr1[i];
        // index++;
        // }

        // for (int i = 0; i < length2; i++) {
        // res[index] = arr2[i];
        // index++;
        // }

        for (int i = 0; i < res.length; i++) {
            System.out.print(res[i] + ", ");
        }
    }
}
