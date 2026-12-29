package Arrays;

public class DiffrenceBetweenMaximumAndMinimum {
    public static void main(String[] args) {
        int[] arr = { 1, 4, 2, 9, 2, 5, 6, 8, 2, 0 };

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length; i++) {
            int ele = arr[i];

            if (max < ele) {
                max = ele;
            }

            if (min > ele) {
                min = ele;
            }
        }

        int diff = max - min;

        System.out.println(diff);

    }
}
