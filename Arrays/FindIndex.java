package Arrays;

public class FindIndex {
    public static void main(String[] args) {
        int[] arr = { 1, 4, 2, 9, 3, 5, 6, 8, 7, 0 };
        int k = 6;
        int ans = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == k) {
                ans = i;
                break;
            }
        }

        System.out.println(ans);
    }
}
