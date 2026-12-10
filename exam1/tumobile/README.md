# Exam 1 · Task 3 · TUMobile (15 P.)

`./gradlew :tumobile:test` · your code goes in **`test/pgdp/tumobile/TUMobileTest.java`**

In this task you don't write the program: you write the **tests**. A car factory builds cars, and some of them are faulty. Write JUnit tests in `TUMobileTest` that pass for a correctly built car and fail for every faulty one.

> **Important**
> - Do not change `Car`, `CarFactory`, `Engine`, `Fueltank` or `Wheel`.
> - Do not create your own `Car`, `CarFactory`, `Engine`, `Fueltank` or `Wheel`. Get every object from the factory: `CarFactory.getInstance().getAssembledCar()`.
> - Only use `@Test`, no parameterized tests. `@BeforeEach` and `@BeforeAll` are fine for setup.

## How grading works

The grader runs your `TUMobileTest` once with a correct car. **All your tests must pass there**, otherwise you get 0 points. Then it runs your tests once for each of 15 different faulty cars. You get 1 point for every faulty car where at least one of your tests fails.

## The parts

**Engine.** Stores the consumption in litres per 100 km (`getConsumption()`). A correctly built engine always has a sensible consumption: no engine runs without fuel, and none produces fuel by magic.

**Fueltank.** Stores the maximum `capacity` and the current `fuelLevel` in litres, both with getters.
- `fill(double amount)` adds as much fuel as fits and **returns the overflow** that did not fit. Example: capacity 3 l, level 1 l, `fill(6)` fills 2 l and returns 4. A negative amount changes nothing and is returned unchanged.
- `consume(double amount)` does the opposite: it takes out as much as there is and returns the part that could not be taken. A negative amount changes nothing and is returned unchanged.
- A correctly built tank never holds a negative amount, and never more than its capacity.

**Wheel.** Has a `diameter`, a `width` and a `pressure` in bar. Wheels are never produced wrongly, so they always have positive values.

**Car.** Consists of an engine, a fuel tank and four wheels (`getFrontLeftWheel()`, `getFrontRightWheel()`, `getRearLeftWheel()`, `getRearRightWheel()`). A car is valid only if:
- no part is missing;
- engine and tank were produced correctly;
- all four wheels have the same diameter and the same width (the pressure may differ);
- each wheel is mounted only once, so one wheel object cannot sit in two places.

`getRange()` returns fuel level / consumption × 100. `getMaxRange()` returns capacity / consumption × 100.

**CarFactory.** Exists only once (`getInstance()`). `getAssembledCar()` returns a car built by the factory.

*Tip: get a fresh car in `@BeforeEach`, so a test that fills or empties the tank cannot affect the next one.*
