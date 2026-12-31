package Arrays;

public class CheckSorted {
    public static void main(String[] args) {
        int[] arr = { 1, 4, 2, 9, 2, 5, 6, 8, 2, 0 };

        boolean isSorted = true;

        for (int i = 1; i < arr.length; i++) {
            if (arr[i - 1] > arr[i]) {
                isSorted = false;
                break;
            }
        }

        System.out.println(isSorted);
    }
}
