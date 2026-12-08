package Loops;

import java.util.Scanner;

public class Largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enetr a number:");
        int n =sc.nextInt();
        int max=0;
        while(n>0){
            int digit =n%10;
            if(max<digit){
                max = digit;
            }
            n=n/10;

        }
        System.out.println("the largest number is:"+max);
    }
}
