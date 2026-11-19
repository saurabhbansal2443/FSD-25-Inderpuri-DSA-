package Loop;

public class FindNumberOFVowels {
    public static void main(String[] args) {

        String str = "Coding";

        int ans = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
                    || ch == 'O' || ch == 'U') {
                ans++;
            }
        }

        System.out.println(ans);

    }
}
