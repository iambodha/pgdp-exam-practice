package pgdp.vehicles;

public class WaterVehicle extends Vehicle implements FuelPowered {
    private final boolean hasStabilizer;

    public WaterVehicle(int uid, boolean hasStabilizer) {
        super(uid, FossilFuels.GASOLINE, FossilFuels.DIESEL);
        this.hasStabilizer = hasStabilizer;
    }

    public boolean hasStabilizer() {
        return hasStabilizer;
    }

    @Override
    public boolean collide(Vehicle other) {
        return other instanceof WaterVehicle && other != this;
    }

    public void dock() {
        ConsoleOutputUtils.printDocked(this);
    }
}
