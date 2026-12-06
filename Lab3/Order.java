import java.util.HashMap;
import java.util.Map;

public class Order {
    private final int id;
    private final User user;
    private final Map<Integer, Integer> items = new HashMap<>();
    private String status = "created";
    private double totalPrice = 0.0;
    private double deliveryTime = 0.0;

    public Order(int id, User user) {
        if (id <= 0) {
            throw new IllegalArgumentException("Order id must be > 0");
        }
        if (user == null) {
            throw new IllegalArgumentException("User must not be null");
        }
        this.id = id;
        this.user = user;
    }

    public void addItem(Product product, int quantity) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be > 0");
        }
        items.merge(product.getId(), quantity, (a, b) -> a + b);
        totalPrice += product.getPrice() * quantity;
    }
    
    public int getId() { 
        return id; 
    }
    public User getUser() { 
        return user; 
    }
    public Map<Integer, Integer> getItems() { 
        return items; 
    }

    public String getStatus() { 
        return status; 
    }
    public void setStatus(String status) {
        if (status == null || status.isBlank()) {
            throw new IllegalArgumentException("Status must not be empty");
        }
        this.status = status;
    }
    
    public double getTotalPrice() { 
        return totalPrice; 
    }

    public double getDeliveryTime() { 
        return deliveryTime; 
    }
    public void setDeliveryTime(double deliveryTime) {
        if (deliveryTime < 0) {
            throw new IllegalArgumentException("Delivery time must be >= 0");
        }
        this.deliveryTime = deliveryTime;
    }
}