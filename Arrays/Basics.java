package Arrays;

public class Basics {
    public static void main(String[] args) {

        // int[] arr; // decleration
        // arr = new int[5]; // intialization

        int[] arr = new int[5];
        int[] arr2 = { 4, 5, 1, 2, 8, 6 };

        // System.out.println(arr);

        // System.out.println(arr2[2]); // access of element

        // change a element
        // arr2[3] = 99;
        // System.out.println(arr2[3]);

        // length of array
        // System.out.println(arr2.length);

        // Iterate in array

        for (int i = 0; i < arr2.length; i++) {
            System.out.println(arr2[i]);
        }

    }
}
