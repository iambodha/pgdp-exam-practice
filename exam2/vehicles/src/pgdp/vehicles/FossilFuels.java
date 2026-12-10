package pgdp.vehicles;

public enum FossilFuels implements EnergySourceType {
    GASOLINE(ConsoleOutputUtils.getGasolineString()),
    DIESEL(ConsoleOutputUtils.getDieselString());

    private final String name;

    FossilFuels(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
