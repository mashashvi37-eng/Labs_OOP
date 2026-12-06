public class User {
    private final int id;
    private final String name;
    private final String address;
    private final int x;
    private final int y;

    public User(int id, String name, String address, int x, int y) {
        if (id <= 0) {
            throw new IllegalArgumentException("User id must be > 0");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("User name must not be empty");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("User address must not be empty");
        }
        if (x < 1 || x > 100) {
            throw new IllegalArgumentException("X coordinate must be in [1, 100]");
        }
        if (y < 1 || y > 100) {
            throw new IllegalArgumentException("Y coordinate must be in [1, 100]");
        }
        this.id = id;
        this.name = name;
        this.address = address;
        this.x = x;
        this.y = y;
    }

    public String getName() { 
        return name; 
    }

    public int getId() { 
        return id; 
    }

    public String getAddress() { 
        return address; 
    }

    public int getX() { 
        return x; 
    }
    
    public int getY() { 
        return y; 
    }
}