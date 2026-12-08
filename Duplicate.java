import java.util.HashSet;

public class Duplicate {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 20, 40, 10, 50};

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < arr.length; i++) {

            if (set.contains(arr[i])) {
                System.out.println("Duplicate: " + arr[i]);
            } else {
                System.out.println("no id found duplicate!!"); 
            set.add(arr[i]);           }
        }
        System.out.println("the array without duplicates:"+set);
    }
}