import java.util.ArrayList;
import java.util.List;

public class Pharmacy {
    private String name;
    private String address;
    private List<Medicine> stock;

    public Pharmacy(String name, String address) {
        setName(name);
        setAddress(address);
        this.stock = new ArrayList<>();
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        } else {
            throw new IllegalArgumentException("Название аптеки не может быть пустым");
        }
    }

    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        if (address != null && !address.isBlank()) {
            this.address = address;
        } else {
            throw new IllegalArgumentException("Адрес не может быть пустым");
        }
    }

    public List<Medicine> getStock() {
        return stock;
    }
    public void setStock(List<Medicine> stock) {
        if (stock != null) {
            this.stock = stock;
        } else {
            throw new IllegalArgumentException("Ассортимент не может быть null");
        }
    }

    public void fillStock(MedicineFactory factory) {
        stock.add(factory.createPill());
        stock.add(factory.createSyrup());
    }

    public String showStock() {
        StringBuilder sb = new StringBuilder("Ассортимент аптеки " + name + " (" + address + "):\n");
        for (Medicine m : stock) {
            sb.append("- ").append(m.getType()).append(": ").append(m.description()).append("\n");
        }
        return sb.toString();
    }

    public Medicine findByName(String name) {
        for (Medicine m : stock) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }
}
