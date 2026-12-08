package Task3;

public class FirstRepeating {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 10, 40};

        boolean found = false;

        for (int i = 0; i < arr.length; i++) {

            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    System.out.println("First repeating element = " + arr[i]);
                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (!found) {
            System.out.println("No repeating element");
        }
    }
}
//optimized code
import java.util.HashMap;

public class FirstRepeating {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 10, 40};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Count frequency
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Find first repeating element
        boolean found = false;

        for (int num : arr) {
            if (map.get(num) > 1) {
                System.out.println("First repeating element = " + num);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No repeating element");
        }
    }
}