package uz.imaan;

import uz.imaan.entity.Product;
import uz.imaan.entity.status.Category;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main{
    static Scanner scanner = new Scanner(System.in);
    static List<Product> products = new ArrayList<>();
    static Cart cart = new Cart();
    public static void main(String[] args) {

        products.add(new Product("Olma",15.000, Category.FRUITS));
        products.add(new Product("Banan",15.000, Category.FRUITS));
        products.add(new Product("Chips",30.000, Category.SNAKE));
        products.add(new Product("Hydrolife",5.000, Category.DRINK));
        products.add(new Product("Rolton",5.000, Category.FOOD));
        products.add(new Product("Hotlunch",5.000, Category.FOOD));
        products.add(new Product("Milka",20.000, Category.SWEET));
        products.add(new Product("Millenium",24.000, Category.SWEET));

        while (true){
            System.out.println("""
                    1. Show products
                    2. Add to cart product
                    3. Show cart
                    4. Remove from cart
                    5. Search
                    0. exit
                    
                    """);
            System.out.println("Enter your choice: ");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> showProducts();
                case 2 -> addToCart();
                case 3 -> cart.showCart();
                case 4 -> removeFromCart();
                case 5 -> searchProducts();
                case 0 -> {
                    System.out.println("Exiting...");
                    return;
                }
                default -> {
                    System.out.println("Invalid choice");
                }
            }
        }
    }

    public static void  showProducts(){
        System.out.println("Products:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println(i + "." + products.get(i));
        }
    }

    public static void addToCart() {
        showProducts();
        System.out.println("Enter product index to add to cart: ");
        int index = scanner.nextInt();
        if (index >= 0 && index < products.size()) {
            cart.addToCart(products.get(index));
        } else {
            System.out.println("Invalid index. No product added to cart.");
        }
    }

    public static void removeFromCart() {
        cart.showCart();
        System.out.println("Enter product index to remove from cart: ");
        int index = scanner.nextInt();
        cart.removeFromCart(index);
    }

    public static void searchProducts() {
        scanner.nextLine();
        System.out.println("Enter product name to search: ");
        String input = scanner.nextLine().toLowerCase().trim();

        boolean found = false;

        for (Product p : products) {
            if(p.getName().toLowerCase().contains(input)) {
                System.out.println(p);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found with name: ");
        }
    }

}
