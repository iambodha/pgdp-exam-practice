package pgdp.vehicles;

public class LandVehicle extends Vehicle implements ElectricPowered {
    protected final byte numberOfTyres;

    public LandVehicle(int uid, byte numberOfTyres) {
        super(uid, RenewableFuels.ELECTRICITY);
        this.numberOfTyres = numberOfTyres;
    }

    @Override
    public boolean collide(Vehicle other) {
        return other instanceof LandVehicle && other != this;
    }

    public void park() {
        ConsoleOutputUtils.printParked(this);
    }
}
