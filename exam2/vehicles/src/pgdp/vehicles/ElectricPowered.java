package pgdp.vehicles;

public interface ElectricPowered extends IsPowered {
    default void charge(double amount) {
        storePowerSource(RenewableFuels.ELECTRICITY, amount);
    }
}
