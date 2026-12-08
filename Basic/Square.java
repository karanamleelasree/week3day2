package Basic;

import java.util.Scanner;

public class Square {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a number:");
        int n =sc.nextInt();
        int Square = n*n;
        System.out.println("the given number square is:"+Square);
    }
}
