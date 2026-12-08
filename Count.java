public class Count {
    public static void main(String[] args) {
        int arr[] ={10,5,70,3,90};
        int even =0;
        int odd =0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]%2==0){
                even++;
            }
            if(arr[i]%2!=0){
                odd++;
            }
        }
        System.out.println("the even elements count is:"+even);
        System.out.println("the odd elements count is"+odd);
    }
}
