package pgdp.vehicles;

public enum RenewableFuels implements EnergySourceType {
    ELECTRICITY(ConsoleOutputUtils.getElectricityString()),
    HYDROGEN(ConsoleOutputUtils.getHydrogenString()),
    BIOFUEL(ConsoleOutputUtils.getBioFuelString());

    private final String name;

    RenewableFuels(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
