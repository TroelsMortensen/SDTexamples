package guard;

public class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        // Applying the Guard Pattern
        Guard.againstEmptyString(name, "Product Name");
        Guard.againstNegative(price, "Product Price");

        this.name = name;
        this.price = price;
    }

    public void updatePrice(double newPrice) {
        Guard.againstNegative(newPrice, "New Price");
        this.price = newPrice;
    }
}
