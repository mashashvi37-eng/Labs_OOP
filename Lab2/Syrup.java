public class Syrup extends Medicine {
    private double volume;
    private String flavor;
    private boolean hasCup;

    public Syrup(String name, double dosage, int price, double volume, String flavor, boolean hasCup) {
        super(name, dosage, price);
        setVolume(volume);
        setFlavor(flavor);
        setHasCup(hasCup);
    }

    public double getVolume(){ 
        return volume;
    }
    public void setVolume(double volume) {
        if (volume > 0) {
            this.volume = volume;
        } else {
            throw new IllegalArgumentException("Объём не может быть отрицательным");
        }
    }

    public String getFlavor(){
        return flavor;
    }
    public void setFlavor(String flavor) {
        if (flavor != null && !flavor.isBlank()) {
            this.flavor = flavor;
        } else {
            throw new IllegalArgumentException("Вкус не может быть пустым");
        }
    }

    public boolean hasCup(){ 
        return hasCup;
    }
    public void setHasCup(boolean hasCup) {
        this.hasCup = hasCup;
    }

    @Override
    public String getType() {
        return "Сироп";
    }

    public double quantityTake() {
        return volume / getDosage();
    }

    public String describeFlavor() {
        return "Сироп со вкусом: " + flavor;
    }

    public String checkCup() {
        if (hasCup) {
            return "Мерный стаканчик в комплекте";
        }
        else {
            return "Мерный стаканчик отсутствует";
        }
    }
}
