package Arrays;

public class Max {
    public static void main(String[] args) {
        int[] arr = { -1, -5, -1, -2, -8, -6 };
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }

        System.out.println(max);
    }
}
