package ie.atu;
import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;

public class Product {
    ArrayList<Product>product= new ArrayList<Product>();
    String productId=new String();
    String name = new String();
    int quantity = new int();
    Double price= new Double();
    static Scanner sc= new Scanner(System.in);
    public static void main(String[] args){
        System.out.print("Enter product id: ");
        String productId =sc.nextLine();
       if (productId==setProductId){
       System.out.println("Sorry this product already exists");
       }
       else{
           String items = product.add(productId);
       }







            for (String s :product) {
                System.out.println("Sorry this product is not in out system");

        System.out.println("Enter product id:");
        System.out.println("Do you want to change the name?:");
        System.out.println("Do you want to change the Price?:");
        System.out.println("Do you want to change the quantity?:");
        System.out.println("Product not found");

    }
    }


    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public Double getPrice() {
        return price;
    }

    public Product() {

    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{}";
    }
}
