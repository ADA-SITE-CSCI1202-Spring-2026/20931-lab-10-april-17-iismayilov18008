public class Product {
    String name;
    double price;
    boolean inStock;

    // Constructor
    public Product(String name, double price, boolean inStock) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
    }

    // toString() method
    @Override
    public String toString() {
        return "Product{name='" + name + "', price=" + price + ", inStock=" + inStock + "}";
    }
}
