public class Main {
    public static void main(String[] args) {
        System.out.println("--- Создание ---");
        Product apple = new Product(1, "Apple", 50.0);
        Product bread = new Product(2, "Bread", 30.0);

        Supplier supplier = new Supplier("Farm");
        supplier.addProductStock(apple, 100);
        supplier.addProductStock(bread, 50);

        Warehouse warehouse = new Warehouse(1, "Main St, 1", 50, 50);
        warehouse.registerProduct(apple);
        warehouse.registerProduct(bread);

        Storekeeper storekeeper = new Storekeeper(1, "Ivan", 300.0);
        Courier courier = new Courier(2, "Petr", 300.0);
        warehouse.addWorker(storekeeper);
        warehouse.addWorker(courier);

        User user = new User(1, "Alice", "Lenina St, 10", 60, 60);
        System.out.println("Созданы товары, поставщик, склад, работники и пользователь.\n");

        System.out.println("--- Пополнение склада ---");
        warehouse.restock(supplier, apple, 80);
        warehouse.restock(supplier, bread, 60);
        assert warehouse.checkStock(1) == 80;
        assert warehouse.checkStock(2) == 50;
        System.out.println("Яблоки: " + warehouse.checkStock(1) + ", Хлеб: " + warehouse.checkStock(2) + "\n");

        System.out.println("--- Создание заказа ---");
        Order order = new Order(1, user);
        order.addItem(apple, 2);
        order.addItem(bread, 1);
        assert order.getTotalPrice() == 130.0;
        System.out.println("Заказ создан. Сумма: " + order.getTotalPrice() + "\n");

        System.out.println("--- Склад принимает заказ ---");
        warehouse.acceptOrder(order);
        assert "accepted".equals(order.getStatus());
        assert warehouse.checkStock(1) == 78;
        assert warehouse.checkStock(2) == 49;
        System.out.println("Заказ принят. Остаток на складе: Яблоки: " + warehouse.checkStock(1) + ", Хлеб: " + warehouse.checkStock(2) + "\n");

        System.out.println("--- Сборка заказа ---");
        double startTime = 1000.0;
        Storekeeper sk = warehouse.assignStorekeeper(order, startTime);
        assert sk == storekeeper;
        sk.finishAssembly();
        assert "assembled".equals(order.getStatus());
        System.out.println("Заказ собран. Статус: " + order.getStatus() + "\n");

        System.out.println("--- Назначение курьера ---");
        double pickupTime = startTime + 3 * 45.0;
        Courier c = warehouse.assignCourier(order, pickupTime);
        assert c == courier;

        double dist = Math.hypot(50 - 60, 50 - 60);
        double expectedTime = dist * 30 + 60 + 60;
        assert Math.abs(order.getDeliveryTime() - expectedTime) < 1e-6;
        System.out.println("Курьер назначен. Ожидаемое время доставки: " + String.format("%.1f", order.getDeliveryTime()) + " сек.\n");

        System.out.println("--- Доставка ---");
        c.deliver(pickupTime + order.getDeliveryTime());
        assert "delivered".equals(order.getStatus());
        System.out.println("Заказ доставлен. Статус: " + order.getStatus());

        assert !c.isAvailableAt(pickupTime + order.getDeliveryTime() + 10);
        assert c.isAvailableAt(pickupTime + order.getDeliveryTime() + dist * 30 + 10);
        System.out.println("Курьер вернулся на склад и снова свободен.\n");

        System.out.println("--- Смена и зарплата ---");
        storekeeper.startShift(startTime, 2);
        assert Math.abs(storekeeper.getSalary() - 600.0) < 1e-6;
        System.out.println("Смена окончена. Зарплата сборщика за 2 часа: " + storekeeper.getSalary() + " руб.\n");

        System.out.println("All tests passed");
    }
}