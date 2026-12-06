import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Warehouse {
    private final int id;
    private final String address;
    private final int[] coords;
    private final Map<Integer, Integer> stock = new HashMap<>();
    private final Map<Integer, Product> catalog = new HashMap<>();
    private final List<Worker> workers = new ArrayList<>();

    public Warehouse(int id, String address, int x, int y) {
        if (id <= 0) {
            throw new IllegalArgumentException("Warehouse id must be > 0");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Warehouse address must not be empty");
        }
        if (x < 1 || x > 100) {
            throw new IllegalArgumentException("X coordinate must be in [1, 100]");
        }
        if (y < 1 || y > 100) {
            throw new IllegalArgumentException("Y coordinate must be in [1, 100]");
        }
        this.id = id;
        this.address = address;
        this.coords = new int[]{x, y};
    }

    public int[] getCoords() { 
        return coords; 
    }
    public Map<Integer, Product> getCatalog() { 
        return catalog; 
    }
    public int getId() { 
        return id; 
    }
    public String getAddress() { 
        return address; 
    }

    public void registerProduct(Product product) {
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }
        catalog.put(product.getId(), product);
    }

    public void addWorker(Worker worker) {
        if (worker == null) {
            throw new IllegalArgumentException("Worker must not be null");
        }
        workers.add(worker);
        worker.setWorkplace(this);
    }

    public void restock(Supplier supplier, Product product, int quantity) {
        if (supplier == null) {
            throw new IllegalArgumentException("Supplier must not be null");
        }
        if (product == null) {
            throw new IllegalArgumentException("Product must not be null");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be positive");
        }
        int delivered = supplier.deliver(product, quantity);
        stock.merge(product.getId(), delivered, (a, b) -> a + b);
    }

    public int checkStock(int productId) {
        return stock.getOrDefault(productId, 0);
    }

    public void acceptOrder(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("Order must not be null");
        }
        if (order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Cannot accept empty order");
        }
        Map<Integer, Integer> realItems = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : order.getItems().entrySet()) {
            int pid = entry.getKey();
            int available = checkStock(pid);
            int take = Math.min(available, entry.getValue());
            if (take > 0) {
                realItems.put(pid, take);
                stock.put(pid, available - take);
            }
        }
        order.getItems().clear();
        order.getItems().putAll(realItems);
        order.setStatus("accepted");
    }

    public Storekeeper assignStorekeeper(Order order, double startTime) {
        if (order == null) {
            throw new IllegalArgumentException("Order must not be null");
        }
        if (startTime < 0) {
            throw new IllegalArgumentException("Start time must be >= 0");
        }
        for (Worker w : workers) {
            if (w instanceof Storekeeper && w.isAvailableAt(startTime)) {
                w.takeOrder(order, startTime);
                return (Storekeeper) w;
            }
        }
        throw new IllegalStateException("No available storekeeper at time");
    }

    public Courier assignCourier(Order order, double pickupTime) {
        if (order == null) {
            throw new IllegalArgumentException("Order must not be null");
        }
        if (pickupTime < 0) {
            throw new IllegalArgumentException("Pickup time must be >= 0");
        }
        for (Worker w : workers) {
            if (w instanceof Courier && w.isAvailableAt(pickupTime)) {
                w.takeOrder(order, pickupTime);
                return (Courier) w;
            }
        }
        throw new IllegalStateException("No available courier at time");
    }
}