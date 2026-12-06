public abstract class Worker {
    private final int id;
    private final String name;
    private final double rate;
    protected Warehouse workplace;
    private double shiftStart;
    private double shiftEnd;
    protected double busyUntil = 0.0;

    public Worker(int id, String name, double rate) {
        if (id <= 0) {
            throw new IllegalArgumentException("Worker id must be > 0");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Worker name must not be empty");
        }
        if (rate <= 0) {
            throw new IllegalArgumentException("Rate must be > 0");
        }
        this.id = id;
        this.name = name;
        this.rate = rate;
    }

    public void setWorkplace(Warehouse warehouse) {
        if (warehouse == null) {
            throw new IllegalArgumentException("Workplace must not be null");
        }
        this.workplace = warehouse;
    }

    public void startShift(double startTime, double hours) {
        if (startTime < 0) {
            throw new IllegalArgumentException("Start time must be >= 0");
        }
        if (hours <= 0) {
            throw new IllegalArgumentException("Shift hours must be > 0");
        }
        this.shiftStart = startTime;
        this.shiftEnd = startTime + hours * 3600;
    }

    public int getId() { 
        return id; 
    }
    public String getName() { 
        return name; 
    }

    public double getSalary() {
        return ((shiftEnd - shiftStart) / 3600.0) * rate;
    }

    public boolean isAvailableAt(double checkTime) {
        return busyUntil <= checkTime;
    }

    protected void setBusyUntil(double until) {
        if (until < 0) {
            throw new IllegalArgumentException("Busy-until time must be >= 0");
        }
        this.busyUntil = until;
    }

    public abstract double takeOrder(Order order, double startTime);
}