public class Product {
    private String name;
    private String category;
    private double price;
    private int quantity;
    private String description;

    public Product(String name, String category, double price, int quantity, String description) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.quantity = quantity;
        this.description = description;
    }

    // Getter & Setter
    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getDescription() {
        return description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double totalValue() {
        return price * quantity;
    }

    public void applyDiscount(double percent) {
        this.price -= this.price * percent / 100;
    }

    @Override
    public String toString() {
        return name + " | " + category + " | Gia: " + price + " | SL: " + quantity + " | " + description;
    }
}
