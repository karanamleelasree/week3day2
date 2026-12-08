package Task3;

public class Reverse {
    public static void main(String[] args) {
        int n=159;
        int temp=n;
        int rev=0;
        while(n>0){
            int digit=n%10;
            rev=rev*10+digit;
            n=n/10;
        }
        if(rev==temp){
            System.out.println("the given no. is polindrome.");
        }
        else{
            System.out.println("the given no. is not a polindrome!!!");
        }
    }
}
