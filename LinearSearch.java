public class LinearSearch {
 public static void main(String[] args) {
    int arr[] = {10,20,30,40,50};
    int key =30;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==key){
            System.out.println("the search element found:"+arr[i]);
        }
        else{
            System.out.println("the element noy found!!");
        }
    }
 }   
}
