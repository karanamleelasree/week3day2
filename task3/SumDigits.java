package Task3;

public class SumDigits {
    public static void main(String[] args) {
        int n = 1234;
        String str = String.valueOf(n);

        int sum = 0;

        for (int i = 0; i < str.length(); i++) {
            int digit = str.charAt(i) - '0';
            sum = sum + digit;
        }

        System.out.println("Sum = " + sum);
    }
}