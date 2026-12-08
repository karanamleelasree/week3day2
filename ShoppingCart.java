import java.util.ArrayList;

class Cart {
    String productName;
    double price;
    int quantity;
    Cart(String productName, double price, int quantity){
        this.productName=productName;
        this.price = price;
        this.quantity=quantity;
    }
    void display(){
        System.out.println("ProductName:"+productName);
        System.out.println("Product price:"+price);
        System.out.println("Product quantity:"+quantity);
    }

}
public class ShoppingCart{
    public static void main(String[] args) {
        
    
    ArrayList<Cart> cart = new ArrayList<>();

        cart.add(new Cart("Laptop", 50000, 1));
        cart.add(new Cart("Mobile",20000,2));
        cart.add(new Cart("Tablet",30000,3));
        System.out.println("shopping cart:");
        for(Cart c:cart){
            System.out.println(c);
        }
        for(Cart c:cart){
           if(c.productName.equals("Mobile"));
                c.quantity=5; 
        }
        cart.removeIf(c -> c.productName.equals("Tablet"));
        double total = 0;
        for(Cart c: cart){
            total += c.price * c.quantity;
        }
        System.out.println("\n updated shopping cart:");
        for(Cart c: cart){
c.display();        }
        System.out.println("Total amount:"+total);
    }
    }

