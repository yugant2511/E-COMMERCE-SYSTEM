package orders;

import cart.ShoppingCart;
import java.util.Date;

public class Order {
    private static int counter = 1000;
    private String orderId;
    private Date orderDate;

    public Order() {
        this.orderId = "ORD" + counter++;
        this.orderDate = new Date();
    }

    public void display(ShoppingCart cart) {
        System.out.println("\n=== ORDER DETAILS ===");
        System.out.println("Order ID: " + orderId);
        System.out.println("Order Date: " + orderDate);

        cart.displayCart();

        double subtotal = cart.getTotalAmount();
        double gst = subtotal * 0.18;

        System.out.println("\nOrder Summary:");
        System.out.printf("Subtotal: ₹%.2f%n", subtotal);
        System.out.printf("GST (18%%): ₹%.2f%n", gst);
        System.out.printf("Final Amount: ₹%.2f%n", subtotal + gst);

        System.out.println("Thank you for your order!");
        System.out.println("\n🎉 ORDER CONFIRMED!");
        System.out.println("Order ID: " + orderId);
        System.out.println("Status: Processing");
        System.out.println("Estimated Delivery: 2024-01-22");
        System.out.println("You will receive email confirmation shortly.");
    }
}
