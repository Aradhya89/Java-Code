// Create a Product class with:
// Product name
// Price
// Quantity
// Store products in an ArrayList and calculate the total bill.
import java.util.ArrayList;


class Main{
    public static void main(String[] args){
        ArrayList<Product> shopingcart = new ArrayList<>();
        shopingcart.add(new Product("Pen",10,5));
        shopingcart.add(new Product("Copy",60,3));
        shopingcart.add(new Product("Maggi",15,3));
        shopingcart.add(new Product("Rice",100,1));

        checkout(shopingcart);


    }

    static int Pricing(Product p1){
        return p1.price * p1.quantity;
    }

    static void checkout(ArrayList<Product> arr){
        int finalamount= 0;
        for( Product p1: arr){
            finalamount += Pricing(p1);
            System.out.printf("%s : %d pcs x %d Rs/pcs = %d Rs\n",p1.name,p1.quantity,p1.price,Pricing(p1));
        }
        System.out.println("Total Bill :" + finalamount + " Rs");

    }

}

class Product{
    String name;
    int price;
    int quantity;

    Product(String n, int p , int q){
        this.name = n;
        this.price = p;
        this.quantity = q;
    }    
}