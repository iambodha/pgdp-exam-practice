package pgdp.vehicles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pgdp.vehicles.Reflect.call;
import static pgdp.vehicles.Reflect.constant;
import static pgdp.vehicles.Reflect.construct;
import static pgdp.vehicles.Reflect.field;
import static pgdp.vehicles.Reflect.method;
import static pgdp.vehicles.Reflect.output;
import static pgdp.vehicles.Reflect.powered;
import static pgdp.vehicles.Reflect.type;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exam 2 · Task 1 · TUMobile Revisited (15 P.)")
class VehiclesTest {
    private static final Class<?> INT = int.class;
    private static final Class<?> BOOL = boolean.class;
    private static final Class<?> DOUBLE = double.class;

    private static Class<?> energy() {
        return type("EnergySourceType");
    }

    private static boolean accepts(Object machine, Object energySource) {
        return (Boolean) call(machine, "acceptsEnergySource", new Class<?>[] {energy()}, energySource);
    }

    private static Object electricity() {
        return constant("RenewableFuels", "ELECTRICITY");
    }

    private static Object hydrogen() {
        return constant("RenewableFuels", "HYDROGEN");
    }

    private static Object gasoline() {
        return constant("FossilFuels", "GASOLINE");
    }

    private static Object diesel() {
        return constant("FossilFuels", "DIESEL");
    }

    private static Object landVehicle(int uid, int tyres) {
        return construct("LandVehicle", new Class<?>[] {INT, byte.class}, uid, (byte) tyres);
    }

    private static Object waterVehicle(int uid, boolean stabilizer) {
        return construct("WaterVehicle", new Class<?>[] {INT, BOOL}, uid, stabilizer);
    }

    private static boolean collide(Object a, Object b) {
        return (Boolean) call(a, "collide", new Class<?>[] {type("Vehicle")}, b);
    }

    private static void assertEnum(String name, String[] constants, String[] strings) {
        Class<?> type = type(name);
        assertTrue(type.isEnum(), name + " must be an enum");
        assertTrue(energy().isAssignableFrom(type), name + " must be an EnergySourceType");
        assertEquals(List.of(constants), Arrays.stream(type.getEnumConstants()).map(c -> ((Enum<?>) c).name()).toList(),
                name + " has the wrong constants");
        Field f = field(type, "name");
        assertEquals(String.class, f.getType(), "The attribute \"name\" in " + name + " must be a String");
        assertTrue(Modifier.isPrivate(f.getModifiers()) && Modifier.isFinal(f.getModifiers()),
                "The attribute \"name\" in " + name + " must be private final");
        for (int i = 0; i < constants.length; i++) {
            assertEquals(strings[i], constant(name, constants[i]).toString());
        }
    }

    @Test
    @DisplayName("1 RenewableFuels (1.5 P.)")
    void renewableFuels() {
        assertTrue(type("EnergySourceType").isInterface(), "EnergySourceType must be an interface");
        method(energy(), "toString");
        assertEnum("RenewableFuels", new String[] {"ELECTRICITY", "HYDROGEN", "BIOFUEL"},
                new String[] {"Electricity", "Hydrogen", "Biofuel"});
    }

    @Test
    @DisplayName("2 FossilFuels (1 P.)")
    void fossilFuels() {
        assertEnum("FossilFuels", new String[] {"GASOLINE", "DIESEL"}, new String[] {"Gasoline", "Diesel"});
    }

    @Test
    @DisplayName("3 IsPowered: acceptsEnergySource and storePowerSource (2 P.)")
    void isPowered() {
        Class<?> type = type("IsPowered");
        Method accepts = method(type, "acceptsEnergySource", energy());
        assertEquals(boolean.class, accepts.getReturnType());
        assertTrue(Modifier.isAbstract(accepts.getModifiers()), "acceptsEnergySource must be abstract");
        assertTrue(method(type, "storePowerSource", energy(), DOUBLE).isDefault(), "storePowerSource must be a default method");

        Object yes = powered("IsPowered", true);
        Object no = powered("IsPowered", false);
        Class<?>[] params = {energy(), DOUBLE};
        assertEquals("Stored 12.5 Diesel successfully.\n", output(() -> call(yes, "storePowerSource", params, diesel(), 12.5)));
        assertEquals("Failed to store 3.0 Hydrogen.\n", output(() -> call(no, "storePowerSource", params, hydrogen(), 3.0)));
    }

    @Test
    @DisplayName("4 ElectricPowered: charge (1 P.)")
    void electricPowered() {
        Class<?> type = type("ElectricPowered");
        assertTrue(type("IsPowered").isAssignableFrom(type), "ElectricPowered must extend IsPowered");
        assertTrue(method(type, "charge", DOUBLE).isDefault(), "charge must be a default method");
        Object machine = powered("ElectricPowered", true);
        assertEquals("Stored 42.0 Electricity successfully.\n",
                output(() -> call(machine, "charge", new Class<?>[] {DOUBLE}, 42.0)));
    }

    @Test
    @DisplayName("5 FuelPowered: refuel (1 P.)")
    void fuelPowered() {
        Class<?> type = type("FuelPowered");
        assertTrue(type("IsPowered").isAssignableFrom(type), "FuelPowered must extend IsPowered");
        assertTrue(method(type, "refuel", energy(), DOUBLE).isDefault(), "refuel must be a default method");
        Object machine = powered("FuelPowered", false);
        assertEquals("Failed to store 7.0 Gasoline.\n",
                output(() -> call(machine, "refuel", new Class<?>[] {energy(), DOUBLE}, gasoline(), 7.0)));
    }

    @Test
    @DisplayName("6 Vehicle: IsPowered, acceptsEnergySource, abstract collide (1.5 P.)")
    void vehicle() {
        Class<?> type = type("Vehicle");
        assertTrue(Modifier.isAbstract(type.getModifiers()), "Vehicle must be abstract");
        assertEquals(List.of(type("IsPowered")), List.of(type.getInterfaces()), "Vehicle should implement IsPowered directly");
        Method collide = method(type, "collide", type);
        assertEquals(boolean.class, collide.getReturnType());
        assertTrue(Modifier.isAbstract(collide.getModifiers()), "collide must be abstract in Vehicle");
        method(type, "acceptsEnergySource", energy());
        Object boat = waterVehicle(1, true);
        assertTrue(accepts(boat, diesel()), "the energy sources from the constructor are accepted");
        assertFalse(accepts(boat, hydrogen()), "other energy sources are not accepted");
    }

    @Test
    @DisplayName("7 LandVehicle (2 P.)")
    void landVehicle() {
        Class<?> type = type("LandVehicle");
        assertEquals(type("Vehicle"), type.getSuperclass(), "LandVehicle must extend Vehicle");
        assertTrue(type("ElectricPowered").isAssignableFrom(type), "LandVehicle must be ElectricPowered");
        Field tyres = field(type, "numberOfTyres");
        assertEquals(byte.class, tyres.getType(), "numberOfTyres should use the smallest fitting type");
        assertTrue(Modifier.isProtected(tyres.getModifiers()), "numberOfTyres must be protected");
        assertTrue(Modifier.isFinal(tyres.getModifiers()), "numberOfTyres never changes, so it must be final");

        Object car = landVehicle(7, 6);
        Object other = landVehicle(8, 4);
        Object boat = waterVehicle(9, false);
        assertEquals(7, call(car, "getUid", new Class<?>[0]));
        assertTrue(accepts(car, electricity()));
        assertFalse(accepts(car, diesel()));
        assertTrue(collide(car, other));
        assertFalse(collide(car, car), "A land vehicle should not collide with itself");
        assertFalse(collide(car, boat));
        assertEquals("LandVehicle#7 parked\n", output(() -> call(car, "park", new Class<?>[0])));
    }

    @Test
    @DisplayName("8 WaterVehicle (1.5 P.)")
    void waterVehicle() {
        Class<?> type = type("WaterVehicle");
        assertEquals(type("Vehicle"), type.getSuperclass(), "WaterVehicle must extend Vehicle");
        assertTrue(type("FuelPowered").isAssignableFrom(type), "WaterVehicle must be FuelPowered");
        Field stabilizer = field(type, "hasStabilizer");
        assertEquals(boolean.class, stabilizer.getType());
        assertTrue(Modifier.isPrivate(stabilizer.getModifiers()) && Modifier.isFinal(stabilizer.getModifiers()),
                "hasStabilizer must be private final");

        Object boat = waterVehicle(3, true);
        Object other = waterVehicle(4, false);
        assertTrue((Boolean) call(boat, "hasStabilizer", new Class<?>[0]));
        assertTrue(accepts(boat, gasoline()));
        assertTrue(accepts(boat, diesel()));
        assertFalse(accepts(boat, electricity()));
        assertTrue(collide(boat, other));
        assertFalse(collide(boat, boat), "A water vehicle should not collide with itself");
        assertFalse(collide(boat, landVehicle(5, 4)));
        assertEquals("WaterVehicle#3 docked\n", output(() -> call(boat, "dock", new Class<?>[0])));
    }

    @Test
    @DisplayName("9 ElectricCar (1 P.)")
    void electricCar() throws IllegalAccessException {
        Class<?> type = type("ElectricCar");
        assertEquals(type("LandVehicle"), type.getSuperclass(), "ElectricCar must extend LandVehicle");
        assertEquals(0, type.getDeclaredFields().length, "ElectricCar needs no attributes of its own");
        Object car = construct("ElectricCar", new Class<?>[] {INT}, 11);
        assertEquals((byte) 4, field(type("LandVehicle"), "numberOfTyres").get(car));
        assertEquals("Stored 9.0 Electricity successfully.\n", output(() -> call(car, "charge", new Class<?>[] {DOUBLE}, 9.0)));
    }

    @Test
    @DisplayName("10 HybridBoat (1 P.)")
    void hybridBoat() {
        Class<?> type = type("HybridBoat");
        assertEquals(type("WaterVehicle"), type.getSuperclass(), "HybridBoat must extend WaterVehicle");
        assertTrue(type("ElectricPowered").isAssignableFrom(type), "HybridBoat must be ElectricPowered");
        assertEquals(0, type.getDeclaredFields().length, "HybridBoat needs no attributes of its own");
        Object boat = construct("HybridBoat", new Class<?>[] {INT, BOOL}, 12, false);
        assertTrue(accepts(boat, electricity()));
        assertTrue(accepts(boat, diesel()));
        assertFalse(accepts(boat, hydrogen()));
        assertFalse((Boolean) call(boat, "hasStabilizer", new Class<?>[0]));
    }

    @Test
    @DisplayName("11 TrafficNetwork: singleton and addVehicle (1.5 P.)")
    void trafficNetwork() throws IllegalAccessException {
        Class<?> type = type("TrafficNetwork");
        assertTrue(Arrays.stream(type.getDeclaredConstructors()).noneMatch(c -> Modifier.isPublic(c.getModifiers())),
                "Constructors should not be accessible from the outside");
        Method get = method(type, "getTrafficNetwork");
        assertTrue(Modifier.isStatic(get.getModifiers()), "getTrafficNetwork must be static");
        Object network;
        try {
            network = get.invoke(null);
            assertSame(network, get.invoke(null), "getTrafficNetwork must always return the same object");
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(e);
        }
        Field land = field(type, "landVehicles");
        Field water = field(type, "waterVehicles");
        assertEquals(List.class, land.getType(), "landVehicles must be declared as a List");
        assertEquals(List.class, water.getType(), "waterVehicles must be declared as a List");
        assertTrue(Modifier.isPrivate(land.getModifiers()) && Modifier.isPrivate(water.getModifiers()));

        List<?> lands = (List<?>) land.get(network);
        List<?> waters = (List<?>) water.get(network);
        int landBefore = lands.size();
        int waterBefore = waters.size();
        Object car = construct("ElectricCar", new Class<?>[] {INT}, 21);
        Object boat = construct("HybridBoat", new Class<?>[] {INT, BOOL}, 22, true);
        Class<?>[] params = {type("Vehicle")};
        call(network, "addVehicle", params, car);
        call(network, "addVehicle", params, boat);
        assertEquals(landBefore + 1, lands.size());
        assertEquals(waterBefore + 1, waters.size());
        assertSame(car, lands.get(lands.size() - 1));
        assertSame(boat, waters.get(waters.size() - 1));
    }
}
