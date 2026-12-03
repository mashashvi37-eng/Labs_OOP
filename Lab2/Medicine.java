
public abstract class Medicine {
    private String name;
    private double dosage;
    private int price;

    public Medicine(String name, double dosage, int price) {
        setName(name);
        setDosage(dosage);
        setPrice(price);
    }


    public String getName() {
        return name;
    }
    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
        else {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }
    }


    public double getDosage() {
        return dosage;
    }
    public void setDosage(double dosage) {
        if (dosage > 0) {
            this.dosage = dosage;
        }
        else {
            throw new IllegalArgumentException("Дозировка не может быть отрицательной");
        }
    }


    public int getPrice() {
        return price;
    }
    public void setPrice(int price) {
        if (price > 0) {
            this.price = price;
        }
        else {
            throw new IllegalArgumentException("Цена не может быть отрицательной");
        }
    }


    public String description() {
        return "Лекарство " + name + " нужно пить по " + String.format("%.2f", dosage) + " в день. Одна упаковка стоит " + price + " рублей.";
    }

    public String take() {
        return "Лекарство " + name + " принято.";
    }

    public int totalPrice(int quantity) {
        return quantity * price;
    }
    
    public abstract String getType();
}
