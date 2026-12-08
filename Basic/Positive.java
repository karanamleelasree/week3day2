package Basic;

import java.util.Scanner;

public class Positive {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a value:");
        int n =sc.nextInt();
        if(n<0){
            System.out.println("the given no. is negative");
        }
        else if(n>0){
            System.out.println("the given no is positive");
        }
        else{
            System.out.println("the given no. is euql to zero");
        }
    }
}
