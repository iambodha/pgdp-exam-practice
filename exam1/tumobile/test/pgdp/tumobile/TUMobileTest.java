package pgdp.tumobile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * YOUR task: write JUnit tests that a correctly built car passes and every faulty car fails.
 * Get every object from CarFactory. Only use @Test (plus @BeforeEach / @BeforeAll for setup).
 */
class TUMobileTest {
    private static final double EPS = 1e-9;
    private Car car;

    @BeforeEach
    void setUp() {
        car = CarFactory.getInstance().getAssembledCar();
    }

    @Test
    void carExists() {
        assertNotNull(car);
    }

    @Test
    void allPartsPresent() {
        assertNotNull(car.getEngine());
        assertNotNull(car.getFueltank());
        assertNotNull(car.getFrontLeftWheel());
        assertNotNull(car.getFrontRightWheel());
        assertNotNull(car.getRearLeftWheel());
        assertNotNull(car.getRearRightWheel());
    }

    @Test
    void engineHasPositiveConsumption() {
        assertTrue(car.getEngine().getConsumption() > 0);
    }

    @Test
    void tankLevelWithinCapacity() {
        Fueltank tank = car.getFueltank();
        assertTrue(tank.getCapacity() > 0);
        assertTrue(tank.getFuelLevel() >= 0);
        assertTrue(tank.getFuelLevel() <= tank.getCapacity());
    }

    @Test
    void fillReturnsOverflow() {
        Fueltank tank = car.getFueltank();
        double free = tank.getCapacity() - tank.getFuelLevel();
        assertEquals(5, tank.fill(free + 5), EPS);
        assertEquals(tank.getCapacity(), tank.getFuelLevel(), EPS);
    }

    @Test
    void fillRejectsNegative() {
        Fueltank tank = car.getFueltank();
        double level = tank.getFuelLevel();
        assertEquals(-3, tank.fill(-3), EPS);
        assertEquals(level, tank.getFuelLevel(), EPS);
    }

    @Test
    void consumeRejectsNegative() {
        Fueltank tank = car.getFueltank();
        double level = tank.getFuelLevel();
        assertEquals(-3, tank.consume(-3), EPS);
        assertEquals(level, tank.getFuelLevel(), EPS);
    }

    @Test
    void consumeReturnsShortfall() {
        Fueltank tank = car.getFueltank();
        double level = tank.getFuelLevel();
        assertEquals(4, tank.consume(level + 4), EPS);
        assertEquals(0, tank.getFuelLevel(), EPS);
    }

    @Test
    void wheelsMatch() {
        Wheel[] wheels = {car.getFrontLeftWheel(), car.getFrontRightWheel(), car.getRearLeftWheel(), car.getRearRightWheel()};
        for (Wheel w : wheels) {
            assertEquals(wheels[0].getDiameter(), w.getDiameter(), EPS);
            assertEquals(wheels[0].getWidth(), w.getWidth(), EPS);
        }
    }

    @Test
    void wheelsAreDistinct() {
        Wheel[] wheels = {car.getFrontLeftWheel(), car.getFrontRightWheel(), car.getRearLeftWheel(), car.getRearRightWheel()};
        for (int i = 0; i < wheels.length; i++) {
            for (int j = i + 1; j < wheels.length; j++) {
                assertNotSame(wheels[i], wheels[j]);
            }
        }
    }

    @Test
    void range() {
        double expected = car.getFueltank().getFuelLevel() / car.getEngine().getConsumption() * 100;
        assertEquals(expected, car.getRange(), EPS);
    }

    @Test
    void maxRange() {
        double expected = car.getFueltank().getCapacity() / car.getEngine().getConsumption() * 100;
        assertEquals(expected, car.getMaxRange(), EPS);
    }
}
