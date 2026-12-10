package pgdp.vehicles;

import java.util.ArrayList;
import java.util.List;

public class TrafficNetwork {
    private static TrafficNetwork instance;

    private final List<LandVehicle> landVehicles = new ArrayList<>();
    private final List<WaterVehicle> waterVehicles = new ArrayList<>();

    private TrafficNetwork() {
    }

    public static TrafficNetwork getTrafficNetwork() {
        if (instance == null) {
            instance = new TrafficNetwork();
        }
        return instance;
    }

    public void addVehicle(Vehicle vehicle) {
        if (vehicle instanceof LandVehicle land) {
            landVehicles.add(land);
        } else if (vehicle instanceof WaterVehicle water) {
            waterVehicles.add(water);
        }
    }

    public List<LandVehicle> getLandVehicles() {
        return landVehicles;
    }

    public List<WaterVehicle> getWaterVehicles() {
        return waterVehicles;
    }
}
