package pgdp.tumobile;

/** Given. Do not change this class. */
public class Engine {
    private final double consumption;

    public Engine(double consumption) {
        this.consumption = consumption;
    }

    /** Litres per 100 km. */
    public double getConsumption() {
        return consumption;
    }
}
