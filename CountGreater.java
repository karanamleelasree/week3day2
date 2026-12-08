package Array;


public class CountGreater {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 40, 50};
        int key = 25;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > key) {
                count++;
            }
        }

        System.out.println("The count of elements greater than " + key + " is: " + count);
    }
}
