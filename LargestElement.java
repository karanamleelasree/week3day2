public class LargestElement {
    public static void main(String[] args) {
        int arr[] ={10,80,60,50};
        int max = arr[0];
        for(int i=0;i<arr.length-1;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        System.out.println("the largest is:"+max);
    }
}
