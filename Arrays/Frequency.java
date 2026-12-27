package Arrays;

public class Frequency {
    public static void main(String[] args) {
        int[] arr = { 1, 4, 2, 9, 2, 5, 6, 8, 2, 0 };

        int k = 2;

        int fre = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == k) {
                fre++;
            }
        }
        System.out.println(fre);

    }
}
