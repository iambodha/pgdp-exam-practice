package pgdp.debug;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Not graded. Your own playground: add test cases here until you trust your fixes.
 * Run it in IntelliJ with the green arrow next to the class name.
 */
class BehaviorTest {
    private BookingSystem system;
    private final Student max = new Student(1, "Max");
    private final Student lea = new Student(2, "Lea");
    private final LocalDate monday = LocalDate.of(2025, 1, 13);

    @BeforeEach
    void setUp() {
        system = new BookingSystem(List.of(new Desk(1), new Desk(2), new Desk(3)));
    }

    @Test
    void simpleBooking() {
        assertTrue(system.addBooking(max, new Booking(max, 1, LocalTime.of(8, 0), LocalTime.of(10, 0), monday)));
    }

    // TODO: add your own cases, e.g. for lea.
}
