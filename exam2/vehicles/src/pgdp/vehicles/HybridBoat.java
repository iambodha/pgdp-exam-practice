package pgdp.vehicles;

public class HybridBoat extends WaterVehicle implements ElectricPowered {
    public HybridBoat(int uid, boolean hasStabilizer) {
        super(uid, hasStabilizer);
    }

    @Override
    public boolean acceptsEnergySource(EnergySourceType type) {
        return type == RenewableFuels.ELECTRICITY || super.acceptsEnergySource(type);
    }
}
