package Task3;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4, 5};

        int[] result = new int[arr.length];
        int index = 0;

        for (int i = 0; i < arr.length; i++) {

            if (index == 0 || arr[i] != result[index - 1]) {
                result[index] = arr[i];
                index++;
            }
        }

        for (int i = 0; i < index; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
//optimized code
public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 1, 2, 2, 3, 4, 4, 5};

        int i = 0;

        for (int j = 1; j < arr.length; j++) {

            if (arr[j] != arr[i]) {
                i++;
                arr[i] = arr[j];
            }
        }

        int uniqueCount = i + 1;

        System.out.println("Unique elements:");

        for (int k = 0; k < uniqueCount; k++) {
            System.out.print(arr[k] + " ");
        }
    }
}