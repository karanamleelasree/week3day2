package Task3;

public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int[] result = new int[arr.length];

        int index = 0;

        for (int i = arr.length - 1; i >= 0; i--) {
            result[index] = arr[i];
            index++;
        }

        System.out.println(java.util.Arrays.toString(result));
    }
}
//optimized code
public class ReverseArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        System.out.println(java.util.Arrays.toString(arr));
    }
}