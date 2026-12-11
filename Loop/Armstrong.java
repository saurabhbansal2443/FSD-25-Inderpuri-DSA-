package Loop;

public class Armstrong {
    public static void main(String[] args) {
        // Armstrong

        int n = 1634;

        int og = n;

        int digitCount = 0;

        for (int i = n; i > 0; i = i / 10) {
            digitCount++;
        }

        int sum = 0;

        while (n > 0) {
            int lastDigit = n % 10;

            int powerCalc = 1;

            for (int i = 1; i <= digitCount; i++) {
                powerCalc = powerCalc * lastDigit;
            }

            sum = sum + powerCalc;

            n = n / 10;

        }

        if (sum == og) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not");
        }

    }
}
