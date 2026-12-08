package Task3;

public class Duplicate {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40};
        boolean found = false;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {

                if (arr[i] == arr[j]) {
                    found = true;
                    break;
                }
            }

            if (found) {
                break;
            }
        }

        if (found) {
            System.out.println("Duplicates found");
        } else {
            System.out.println("No duplicates");
        }
    }
}
//optimized code
import java.util.HashSet;

public class Duplicate {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40};

        HashSet<Integer> set = new HashSet<>();
        boolean found = false;

        for (int num : arr) {
            if (set.contains(num)) {
                found = true;
                break;
            }

            set.add(num);
        }

        System.out.println(found ? "Duplicates found" : "No duplicates");
    }
}