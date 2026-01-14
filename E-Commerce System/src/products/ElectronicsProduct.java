package products;

public class ElectronicsProduct extends Product {
    private String brand;
    private int warranty;

    public ElectronicsProduct(String id, String name, double price, String description,
                              int stock, String brand, int warranty) {
        super(id, name, price, description, stock);
        this.brand = brand;
        this.warranty = warranty;
    }

    @Override
    public double calculateDiscount() {
        return price * 0.10;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Electronics");
        System.out.println("Brand: " + brand);
        System.out.println("Warranty: " + warranty + " months");
        System.out.println("----------------------------------------");
    }
}
