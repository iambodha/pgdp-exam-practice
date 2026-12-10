package pgdp.vehicles;

public interface IsPowered {
    boolean acceptsEnergySource(EnergySourceType type);

    default void storePowerSource(EnergySourceType type, double amount) {
        if (acceptsEnergySource(type)) {
            ConsoleOutputUtils.printStorePowerSourceSuccess(type, amount);
        } else {
            ConsoleOutputUtils.printStorePowerSourceFailure(type, amount);
        }
    }
}
