public class Storekeeper extends Worker {
    private Order currentOrder;

    public Storekeeper(int id, String name, double rate) {
        super(id, name, rate);
    }

    @Override
    public double takeOrder(Order order, double startTime) {
        if (order == null) {
            throw new IllegalArgumentException("Order must not be null");
        }
        if (startTime < 0) {
            throw new IllegalArgumentException("Start time must be >= 0");
        }
        if (order.getItems().isEmpty()) {
            throw new IllegalArgumentException("Cannot assemble empty order");
        }
        this.currentOrder = order;
        int totalItems = 0;
        for (int qty : order.getItems().values()) {
            totalItems += qty;
        }
        double assemblyTime = totalItems * 45.0;
        setBusyUntil(startTime + assemblyTime);
        return assemblyTime;
    }

    public void finishAssembly() {
        if (currentOrder == null) {
            throw new IllegalStateException("No current order to finish");
        }
        currentOrder.setStatus("assembled");
        currentOrder = null;
    }
}