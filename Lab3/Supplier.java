import java.util.HashMap;
import java.util.Map;

public class Supplier {
    private final String name;
    private final Map<Integer, Integer> products = new HashMap<>();

    public Supplier(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Supplier name must not be empty");
        }
        this.name = name;
    }

    public String getName() { 
        return name; 
    }

    public void addProductStock(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be > 0");
        }
        products.merge(product.getId(), quantity, (a, b) -> a + b);
    }

    public int deliver(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be > 0");
        }
        int available = products.getOrDefault(product.getId(), 0);
        int toDeliver = Math.min(available, quantity);
        products.put(product.getId(), available - toDeliver);
        return toDeliver;
    }
}