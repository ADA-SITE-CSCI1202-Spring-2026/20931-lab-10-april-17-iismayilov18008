import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {

        // Create and populate list
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 1200, true));
        products.add(new Product("Mouse", 25, true));
        products.add(new Product("Keyboard", 45, false));
        products.add(new Product("Headphones", 40, true));
        products.add(new Product("Monitor", 200, true));

        // Predicate: price < 50 AND in stock
        Predicate<Product> isAffordable =
                p -> p.price < 50 && p.inStock;

        // Remove items that are NOT affordable
        products.removeIf(isAffordable.negate());

        // Print result
        products.forEach(System.out::println);
    }
}
