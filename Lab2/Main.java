public class Main {
    public static void main(String[] args) {
        Pharmacy pharmacy = new Pharmacy("Аптека №1", "ул. Ленина, 10");

        MedicineFactory cold = new ColdFactory("ФармСтандарт", "Россия", "001");
        MedicineFactory heart = new HeartFactory("БиоФарм", "Германия", "002");

        pharmacy.fillStock(cold);
        pharmacy.fillStock(heart);

        System.out.println(pharmacy.showStock());

        Medicine found = pharmacy.findByName("Валидол");
        if (found != null) {
            System.out.println("Найдено: " + found.description());
        } 
        else {
            System.out.println("Лекарство не найдено");
        }
    }
}
