package Task3;

public class Frequency {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 20};
        int key = 20;

        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == key) {
                count++;
            }
        }

        System.out.println("Frequency = " + count);
    }
}
//optimized code
import java.util.HashMap;

public class Frequency {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 20};

        HashMap<Integer, Integer> map = new HashMap<>();

        // Build frequency map
        for (int num : arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // Search frequency of different elements
        int key = 20;

        System.out.println("Frequency = " + map.getOrDefault(key, 0));

        System.out.println("Frequency of 10 = " + map.getOrDefault(10, 0));
        System.out.println("Frequency of 30 = " + map.getOrDefault(30, 0));
        System.out.println("Frequency of 50 = " + map.getOrDefault(50, 0));
    }
}