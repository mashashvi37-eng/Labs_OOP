public class Pill extends Medicine {
    private int countInPack;
    private String form;
    private boolean solubility;

    public Pill(String name, double dosage, int price, int countInPack, String form, boolean solubility) {
        super(name, dosage, price);
        setCountInPack(countInPack);
        setForm(form);
        setSolubility(solubility);
    }

    public int getCountInPack() {
        return countInPack;
    }
    public void setCountInPack(int countInPack) {
        if (countInPack > 0) {
            this.countInPack = countInPack;
        }
        else {
            throw new IllegalArgumentException("Количество таблеток не может быть отрицательным");
        }
    }

    public String getForm() {
        return form;
    }
    public void setForm(String form) {
        if (form != null && !form.isBlank()) {
            this.form = form;
        }
        else {
            throw new IllegalArgumentException("Название формы не может быть пустым");
        }
    }
    
    public boolean isSolubility() {
        return solubility;
    }
    public void setSolubility(boolean solubility) {
        this.solubility = solubility;
    }

    public double priceOne() {
        return (double) getPrice() / countInPack;
    }

    public String instruction() { 
        if (solubility) {
            return "Таблетку следует растворить в стакане теплой воды и выпить";
        }
        else {
            return "Таблетку следует принять, запив стаканом теплой воды";
        }
    }

    public String breakPill(int parts) {
        if (parts < 2) {
            return "Делить таблетку можно минимум на 2 части";
        }
        else {
            return "Таблетка разделена на " + parts + " частей.";
        }
    }

    @Override
    public String getType() {
        return "Таблетки";
    }
}
