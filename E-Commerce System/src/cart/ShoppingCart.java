package cart;

import java.util.*;
import products.Product;

public class ShoppingCart {
    private final List<CartItem> items = new ArrayList<>();

    public void addItem(Product product, int qty) {
        items.add(new CartItem(product, qty));
    }

    public double getTotalAmount() {
        double total = 0;
        for (CartItem item : items)
            total += item.getTotal();
        return total;
    }

    public void displayCart() {
        System.out.println("\n=== SHOPPING CART ===");
        System.out.printf("%-15s %-20s %-10s %-10s %-12s%n",
                "Product ID", "Name", "Price", "Qty", "Total");
        System.out.println("----------------------------------------------------------------------");

        for (CartItem item : items) {
            Product p = item.getProduct();
            System.out.printf("%-15s %-20s ₹%-9.2f %-10d ₹%-11.2f%n",
                    p.getId(), p.getName(), p.getFinalPrice(),
                    item.getQuantity(), item.getTotal());
        }

        System.out.println("----------------------------------------------------------------------");
        System.out.printf("Total Amount: ₹%.2f%n", getTotalAmount());
    }
}
