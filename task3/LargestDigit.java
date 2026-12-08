package Task3;

public class LargestDigit {
    public static void main(String[] args) {
        int n = 5832;
        int temp = n;

        int count = 0;

        // Count the number of digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int[] arr = new int[count];

        // Store digits in array
        for (int i = count - 1; i >= 0; i--) {
            arr[i] = n % 10;
            n = n / 10;
        }

        // Find largest digit
        int max = arr[0];

        for (int i = 1; i < count; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Largest digit = " + max);
    }
}