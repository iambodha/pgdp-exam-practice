package pgdp.tumobile;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * YOUR task: write JUnit tests that a correctly built car passes and every faulty car fails.
 * Get every object from CarFactory. Only use @Test (plus @BeforeEach / @BeforeAll for setup).
 */
class TUMobileTest {
    private Car car;

    @BeforeEach
    void setUp() {
        car = CarFactory.getInstance().getAssembledCar();
    }

    @Test
    void carExists() {
        assertNotNull(car);
    }

    // TODO: add more tests.
}
