package Task3;

public class Prime {
    public static void main(String[] args) {
        int n= 2;
        int count =0;
        for(int i=2;i<n;i++){
            count++;
        }
        if(count<=3){
            System.out.println("the given no is prime");
        }
        else{
            System.out.println("the given no is not prime!!");
        }
    }
}
//optimized code
int n = 29;
boolean prime = true;

if (n <= 1) {
    prime = false;
}

for (int i = 2; i <= n / i; i++) {
    if (n % i == 0) {
        prime = false;
        break;
    }
}

System.out.println(prime ? "Prime" : "Not Prime");