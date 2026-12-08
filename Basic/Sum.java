package Basic;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a value:");
        int a =sc.nextInt();
        System.out.println("Enter b value:");
        int b=sc.nextInt();
        int sum =a+b;
        System.out.println("the sum of two numbers is:"+sum);
    }
}
