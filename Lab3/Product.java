public class Product {
    private final int id;
    private final String name;
    private final double price;

    public Product(int id, String name, double price) {
        if (id <= 0) {
            throw new IllegalArgumentException("Product id must be > 0");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name must not be empty");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Product price must be >= 0");
        }
        this.id = id;
        this.name = name;
        this.price = price;
    }
    
    public int getId() {
        return id; 
    }

    public String getName() { 
        return name; 
    }

    public double getPrice() { 
        return price; 
    }
}