package pgdp.tumobile;

/** Given. Do not change this class. */
public class Wheel {
    private final double diameter;
    private final double width;
    private final double pressure;

    public Wheel(double diameter, double width, double pressure) {
        this.diameter = diameter;
        this.width = width;
        this.pressure = pressure;
    }

    public double getDiameter() {
        return diameter;
    }

    public double getWidth() {
        return width;
    }

    /** Tyre pressure in bar. */
    public double getPressure() {
        return pressure;
    }
}
