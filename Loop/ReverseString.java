package Loop;

public class ReverseString {
    public static void main(String[] args) {
        // Write a program that asks the user to enter a string and then prints the
        // reverse of that string using a loop.

        String str = "Hello"; // 0lleH
        String res = "";

        int length = str.length();

        for (int i = length - 1; i >= 0; i--) {
            char ch = str.charAt(i);
            res = res + ch;
        }

        System.out.println(res);

    }
}
