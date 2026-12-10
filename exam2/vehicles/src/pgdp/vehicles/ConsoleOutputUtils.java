package pgdp.vehicles;

/** Given. Use these strings and print methods so you never mistype an output. */
public final class ConsoleOutputUtils {
    private ConsoleOutputUtils() {
    }

    public static String getElectricityString() {
        return "Electricity";
    }

    public static String getHydrogenString() {
        return "Hydrogen";
    }

    public static String getBioFuelString() {
        return "Biofuel";
    }

    public static String getGasolineString() {
        return "Gasoline";
    }

    public static String getDieselString() {
        return "Diesel";
    }

    public static void printStorePowerSourceSuccess(EnergySourceType type, double amount) {
        System.out.println("Stored " + amount + " " + type + " successfully.");
    }

    public static void printStorePowerSourceFailure(EnergySourceType type, double amount) {
        System.out.println("Failed to store " + amount + " " + type + ".");
    }

    public static void printParked(LandVehicle vehicle) {
        System.out.println(vehicle + " parked");
    }

    public static void printDocked(WaterVehicle vehicle) {
        System.out.println(vehicle + " docked");
    }
}
