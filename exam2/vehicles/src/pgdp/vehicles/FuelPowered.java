package pgdp.vehicles;

public interface FuelPowered extends IsPowered {
    default void refuel(EnergySourceType type, double amount) {
        storePowerSource(type, amount);
    }
}
