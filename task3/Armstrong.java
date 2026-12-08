package Task3;

public class Armstrong {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;

        int count = 0;

        // Count digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        int[] arr = new int[count];

        // Store digits
        temp = n;

        for (int i = count - 1; i >= 0; i--) {
            arr[i] = temp % 10;
            temp = temp / 10;
        }

        int sum = 0;

        // Calculate powers
        for (int i = 0; i < count; i++) {
            sum += (int) Math.pow(arr[i], count);
        }

        if (sum == n) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }
    }
}
//optimized code
public class Armstrong {
    public static void main(String[] args) {
        int n = 153;
        int temp = n;

        int count = 0;

        // Count digits
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }

        temp = n;
        int sum = 0;

        // Extract digits and calculate powers
        while (temp > 0) {
            int digit = temp % 10;

            sum += (int) Math.pow(digit, count);

            temp = temp / 10;
        }

        if (sum == n) {
            System.out.println("Armstrong number");
        } else {
            System.out.println("Not an Armstrong number");
        }
    }
}