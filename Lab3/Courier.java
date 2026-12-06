public class Courier extends Worker {
    private Order currentOrder;

    public Courier(int id, String name, double rate) {
        super(id, name, rate);
    }

    @Override
    public double takeOrder(Order order, double pickupTime) {
        if (order == null) {
            throw new IllegalArgumentException("Order must not be null");
        }
        if (pickupTime < 0) {
            throw new IllegalArgumentException("Pickup time must be >= 0");
        }
        this.currentOrder = order;
        order.setStatus("delivering");

        int[] wh = workplace.getCoords();
        double distance = Math.hypot(wh[0] - order.getUser().getX(), wh[1] - order.getUser().getY());
        double travelTime = distance * 30.0;
        double deliveryTime = travelTime + 60 + 60;
        double returnTravelTime = travelTime;

        setBusyUntil(pickupTime + deliveryTime + returnTravelTime);
        order.setDeliveryTime(deliveryTime);
        return deliveryTime;
    }

    public boolean deliver(double currentTime) {
        if (currentOrder == null) {
            throw new IllegalStateException("Courier has no order to deliver");
        }
        if (currentTime < 0) {
            throw new IllegalArgumentException("Current time must be >= 0");
        }
        currentOrder.setStatus("delivered");
        currentOrder = null;
        return true;
    }
}