package pgdp.tumobile;

/** Given. Do not change this class. */
public class Car {
    private final Engine engine;
    private final Fueltank fueltank;
    private final Wheel frontLeftWheel;
    private final Wheel frontRightWheel;
    private final Wheel rearLeftWheel;
    private final Wheel rearRightWheel;

    public Car(Engine engine, Fueltank fueltank, Wheel frontLeftWheel, Wheel frontRightWheel,
               Wheel rearLeftWheel, Wheel rearRightWheel) {
        this.engine = engine;
        this.fueltank = fueltank;
        this.frontLeftWheel = frontLeftWheel;
        this.frontRightWheel = frontRightWheel;
        this.rearLeftWheel = rearLeftWheel;
        this.rearRightWheel = rearRightWheel;
    }

    public Engine getEngine() {
        return engine;
    }

    public Fueltank getFueltank() {
        return fueltank;
    }

    public Wheel getFrontLeftWheel() {
        return frontLeftWheel;
    }

    public Wheel getFrontRightWheel() {
        return frontRightWheel;
    }

    public Wheel getRearLeftWheel() {
        return rearLeftWheel;
    }

    public Wheel getRearRightWheel() {
        return rearRightWheel;
    }

    /** Range with the current fuel level in km: fuel level / consumption * 100. */
    public double getRange() {
        return fueltank.getFuelLevel() / engine.getConsumption() * 100;
    }

    /** Range with a full tank in km: capacity / consumption * 100. */
    public double getMaxRange() {
        return fueltank.getCapacity() / engine.getConsumption() * 100;
    }
}
