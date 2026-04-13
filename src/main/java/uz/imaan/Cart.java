package uz.imaan;

import uz.imaan.entity.Product;

import java.util.ArrayList;

public class Cart implements Buyable{

    ArrayList<Product> products = new ArrayList<>();

    @Override
    public void addToCart(Product product) {
        products.add(product);
        System.out.println("Product added to cart: " + product.getName());
    }

    public void removeFromCart(int index) {
        if(index >= 0 && index < products.size()) {
            System.out.println("Product removed from cart: " + products.get(index).getName());
            products.remove(index);
        } else {
            System.out.println("Invalid index. No product removed.");
        }
    }

    public void showCart(){
        if(products.isEmpty()){
            System.out.println("Your cart is empty.");
            return;
        }
        System.out.println("Products in your cart:");
        for(int i = 0; i < products.size(); i++) {
            System.out.println(i + "." + products.get(i));
        }
    }

    public double getTotalPrice(){
        double sum = 0;

        for(Product p : products) {
            sum += p.getPrice();
        }
        return sum;
    }
}


