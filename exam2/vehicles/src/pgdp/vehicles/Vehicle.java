package pgdp.vehicles;

public abstract class Vehicle implements IsPowered {
    private final int uid;
    private final EnergySourceType[] energySources;

    public Vehicle(int uid, EnergySourceType... energySources) {
        this.uid = uid;
        this.energySources = energySources;
    }

    public int getUid() {
        return uid;
    }

    @Override
    public boolean acceptsEnergySource(EnergySourceType type) {
        for (EnergySourceType source : energySources) {
            if (source == type) {
                return true;
            }
        }
        return false;
    }

    public abstract boolean collide(Vehicle other);

    @Override
    public String toString() {
        return getClass().getSimpleName() + "#" + uid;
    }
}
