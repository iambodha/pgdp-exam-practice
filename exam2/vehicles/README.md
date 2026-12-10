# Exam 2 · Task 1 · TUMobile Revisited (15 P.)

`./gradlew :vehicles:test` · code in `src/pgdp/vehicles/`

Implement some classes, enums and interfaces. **Every file already exists**, so you don't need to create new ones. The tests use reflection, which means everything compiles while your files are still empty, and each part gets its points on its own.

- Use `ConsoleOutputUtils` for all strings and outputs so you never mistype one. Typos in outputs cost points.
- Use exactly the required signatures and parameter orders.
- Declare attributes that can never change as `final`.
- Use the `main` method in `Main` to try things out.

We look at a traffic network in which different vehicles move around, and classify those vehicles.

- `EnergySourceType` is the interface for every kind of energy. It also requires each energy source to provide a `toString()` method that returns a readable string.
- `Vehicle` is the superclass of all vehicles. It already stores a unique identifier `uid` and the energy sources the vehicle can use.

## 1. RenewableFuels (1.5 P.)

Implement the enum `RenewableFuels`, which is an `EnergySourceType`. Its values are `ELECTRICITY`, `HYDROGEN` and `BIOFUEL`. Each value stores its readable name in an attribute `name`: `"Electricity"`, `"Hydrogen"` and `"Biofuel"`. `toString()` returns it. The strings are also available through `ConsoleOutputUtils.getElectricityString()` and the related methods.

## 2. FossilFuels (1 P.)

Same for the enum `FossilFuels` with `GASOLINE` (`"Gasoline"`) and `DIESEL` (`"Diesel"`).

## 3. IsPowered (2 P.)

Implement the interface `IsPowered` for all machines that have a drive. It declares `boolean acceptsEnergySource(EnergySourceType)`, which every machine implements to decide whether it can use an energy source. It also has a **default** method `void storePowerSource(EnergySourceType, double)` that prints

- `Stored <amount> <energy source> successfully.` if the energy source is accepted, or
- `Failed to store <amount> <energy source>.` if it is not.

Use `ConsoleOutputUtils.printStorePowerSourceSuccess` and `printStorePowerSourceFailure`.

## 4. ElectricPowered (1 P.)

The interface `ElectricPowered` stands for all electrically driven machines, and each of them is also `IsPowered`. Its default method `void charge(double)` stores the given amount of `RenewableFuels.ELECTRICITY` (see 3).

## 5. FuelPowered (1 P.)

The interface `FuelPowered` stands for all fuel-driven machines, and each of them is also `IsPowered`. Its default method `void refuel(EnergySourceType, double)` tries to store the given amount of fuel (see 3).

## 6. Vehicle (1.5 P.)

Every vehicle is powered (`IsPowered`) and accepts exactly the energy sources passed to its constructor. Vehicle also declares the abstract public method `boolean collide(Vehicle other)`.

## 7. LandVehicle (2 P.)

A `LandVehicle` is a vehicle on land. Land vehicles are all electric, so it implements `ElectricPowered`, and it accepts **only** electricity.

- It stores the fixed number of tyres `numberOfTyres`. There are never more than 100, so choose the **smallest** fitting data type. Subclasses may access the attribute directly without a getter. All other classes may not.
- Constructor: `LandVehicle(int uid, byte numberOfTyres)`.
- A land vehicle can only collide with **other** land vehicles, and never with itself.
- `void park()` prints `<vehicle> parked` (`ConsoleOutputUtils.printParked`).

## 8. WaterVehicle (1.5 P.)

A `WaterVehicle` is a vehicle on water. It runs on fuel (`FuelPowered`) and accepts `GASOLINE` and `DIESEL`.

- It stores whether it has a stabilizer in the unchangeable attribute `hasStabilizer`, with the getter `boolean hasStabilizer()`.
- Constructor: `WaterVehicle(int uid, boolean hasStabilizer)`.
- A water vehicle can only collide with **other** water vehicles.
- `void dock()` prints `<vehicle> docked` (`ConsoleOutputUtils.printDocked`).

## 9. ElectricCar (1 P.)

Electric cars are land vehicles. Every electric car has 4 tyres, so its constructor `ElectricCar(int uid)` only takes the identifier. It needs no attributes of its own.

## 10. HybridBoat (1 P.)

A hybrid boat is a water vehicle that can additionally run on electricity (`ElectricPowered`). It accepts electricity, gasoline and diesel. Constructor: `HybridBoat(int uid, boolean hasStabilizer)`, passing both values to `WaterVehicle` in the same order. It needs no attributes of its own.

## 11. TrafficNetwork (1.5 P.)

There may only ever be **one** `TrafficNetwork` object. Write `public static TrafficNetwork getTrafficNetwork()`, which creates the object the first time and afterwards always returns the same reference. Other classes must not be able to create an object any other way.

A traffic network stores two private generic lists, declared with the interface type `List`: `landVehicles` for `LandVehicle`s and `waterVehicles` for `WaterVehicle`s. `addVehicle(Vehicle)` appends a vehicle to the matching list. Vehicles of neither type are not added anywhere.
