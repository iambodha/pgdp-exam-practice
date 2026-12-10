package pgdp.tumobile;

/** Given. Do not change this class. */
public class Fueltank {
    private final double capacity;
    private double fuelLevel;

    public Fueltank(double capacity, double fuelLevel) {
        this.capacity = capacity;
        this.fuelLevel = fuelLevel;
    }

    public double getCapacity() {
        return capacity;
    }

    public double getFuelLevel() {
        return fuelLevel;
    }

    protected void setFuelLevel(double fuelLevel) {
        this.fuelLevel = fuelLevel;
    }

    /**
     * Fills in as much of {@code amount} as fits and returns the overflow that did not fit.
     * A negative amount changes nothing and is returned unchanged.
     */
    public double fill(double amount) {
        if (amount < 0) {
            return amount;
        }
        double accepted = Math.min(amount, capacity - fuelLevel);
        fuelLevel += accepted;
        return amount - accepted;
    }

    /**
     * Takes out as much of {@code amount} as there is and returns the part that could not be taken.
     * A negative amount changes nothing and is returned unchanged.
     */
    public double consume(double amount) {
        if (amount < 0) {
            return amount;
        }
        double taken = Math.min(amount, fuelLevel);
        fuelLevel -= taken;
        return amount - taken;
    }
}
