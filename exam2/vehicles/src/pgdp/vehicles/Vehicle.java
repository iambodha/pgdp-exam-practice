package pgdp.vehicles;

// TODO: every vehicle is powered.
public abstract class Vehicle {
    private final int uid;
    private final EnergySourceType[] energySources;

    public Vehicle(int uid, EnergySourceType... energySources) {
        this.uid = uid;
        this.energySources = energySources;
    }

    public int getUid() {
        return uid;
    }

    // TODO: acceptsEnergySource and the abstract method collide.

    @Override
    public String toString() {
        return getClass().getSimpleName() + "#" + uid;
    }
}
