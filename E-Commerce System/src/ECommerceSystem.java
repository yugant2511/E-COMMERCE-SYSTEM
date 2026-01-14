import cart.*;
import java.util.*;
import orders.*;
import products.*;

public class ECommerceSystem {

    static Scanner sc = new Scanner(System.in);
    static ShoppingCart cart = new ShoppingCart();

    public static void main(String[] args) {

        Product phone = new ElectronicsProduct(
                "E001", "Smartphone X", 50000,
                "Latest smartphone with 5G", 50,
                "TechBrand", 24);

        Product shirt = new ClothingProduct(
                "C001", "Cotton T-Shirt", 1200,
                "100% Cotton T-Shirt", 100,
                "M", "Blue", "Cotton");

        Product book = new BookProduct(
                "B001", "Java Programming", 800,
                "Learn Java from scratch", 75,
                "John Doe", "978-3-16-148410-0", 400);

        while (true) {
            System.out.println("\n=== E-COMMERCE SYSTEM ===");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Update Cart");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.println("\n=== AVAILABLE PRODUCTS ===\n");
                    System.out.println(" ELECTRONICS:");
                    phone.displayInfo();
                    System.out.println("\n CLOTHING:");
                    shirt.displayInfo();
                    System.out.println("\n BOOKS:");
                    book.displayInfo();
                }
                case 2 -> {
                    System.out.print("\nEnter Product ID to add: ");
                    String id = sc.next();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    if (!id.equals("E001")) if (id.equals("C001")) cart.addItem(shirt, qty);
                    else if (id.equals("B001")) cart.addItem(book, qty);
                    else cart.addItem(phone, qty);

                    System.out.println(" Item added to cart!");
                }
                case 3 -> cart.displayCart();
                case 5 -> {
                    OrderManager manager = new OrderManager();
                    manager.placeOrder(cart);
                }
                case 6 -> System.exit(0);
            }
        }
    }
}
