package pgdp.debug;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exam 3 · Task 2 · Debug (10 P.)")
class BookingSystemTest {
    private static final LocalDate MON = LocalDate.of(2025, 1, 13);

    private BookingSystem system;
    private final Student max = new Student(1, "Max");
    private final Student lea = new Student(2, "Lea");
    private final Student ali = new Student(3, "Ali");

    @BeforeEach
    void setUp() {
        system = new BookingSystem(List.of(new Desk(1), new Desk(2), new Desk(3)));
    }

    private static Booking booking(Student s, int desk, String begin, String end, int dayOffset) {
        return new Booking(s, desk, LocalTime.parse(begin), LocalTime.parse(end), MON.plusDays(dayOffset));
    }

    @Test
    @DisplayName("1 addBooking: time limits and unknown desks (1.5 P.)")
    void addLimits() {
        assertTrue(system.addBooking(max, booking(max, 1, "08:00", "16:00", 0)), "exactly 8 hours are allowed");
        assertFalse(system.addBooking(lea, booking(lea, 2, "08:00", "16:01", 0)), "more than 8 hours are not allowed");
        assertFalse(system.addBooking(lea, booking(lea, 9, "08:00", "09:00", 0)), "desk 9 does not exist");
        for (int day = 1; day <= 4; day++) {
            assertTrue(system.addBooking(max, booking(max, 1, "08:00", "16:00", day)), "40 hours per week are allowed");
        }
        assertFalse(system.addBooking(max, booking(max, 2, "17:00", "18:00", 4)), "more than 40 hours per week");
    }

    @Test
    @DisplayName("1 addBooking: conflicts (1.5 P.)")
    void addConflicts() {
        assertTrue(system.addBooking(max, booking(max, 2, "10:00", "12:00", 0)));
        assertTrue(system.addBooking(max, booking(max, 2, "10:00", "12:00", 1)), "same time on another day is fine");
        assertFalse(system.addBooking(max, booking(max, 3, "11:00", "13:00", 0)), "Max cannot sit at two desks at once");
        assertFalse(system.addBooking(lea, booking(lea, 2, "11:30", "14:00", 0)), "desk 2 is taken by Max");
        assertTrue(system.addBooking(lea, booking(lea, 2, "12:00", "14:00", 0)), "back-to-back bookings are fine");
        assertTrue(system.addBooking(ali, booking(ali, 2, "14:00", "15:00", 0)));
        assertTrue(system.addBooking(lea, booking(lea, 3, "10:00", "11:00", 0)), "another desk at the same time is fine");
    }

    @Test
    @DisplayName("2 removeBooking (2 P.)")
    void remove() {
        Booking a = booking(max, 1, "08:00", "09:00", 0);
        Booking b = booking(max, 1, "08:00", "09:00", 1);
        Booking c = booking(max, 1, "08:00", "09:00", 2);
        assertFalse(system.removeBooking(max, a), "Max has no bookings yet");
        system.addBooking(max, a);
        system.addBooking(max, b);
        system.addBooking(max, c);
        assertFalse(system.removeBooking(max, booking(max, 3, "18:00", "19:00", 4)), "this booking does not exist");
        assertTrue(system.removeBooking(max, a));
        assertTrue(system.addBooking(lea, booking(lea, 1, "08:00", "09:00", 0)), "the desk is free again");
        assertTrue(system.removeBooking(max, b), "a failed removal must not count as a cancellation");
        assertFalse(system.removeBooking(max, c), "only two cancellations per week");
        assertEquals(List.of(c), system.displayBookings(max, BookingSystem.BY_DATE));
    }

    @Test
    @DisplayName("3 displayBookings sorts by the comparators in order (2 P.)")
    void display() {
        Booking b1 = booking(max, 2, "08:00", "09:30", 0);
        Booking b2 = booking(max, 2, "10:00", "12:00", 1);
        Booking b3 = booking(max, 1, "14:00", "16:00", 1);
        Booking b4 = booking(max, 3, "09:00", "11:00", 2);
        Booking b5 = booking(max, 2, "15:00", "17:00", 0);
        for (Booking b : List.of(b1, b2, b3, b4, b5)) {
            assertTrue(system.addBooking(max, b));
        }
        assertEquals(List.of(b1, b5, b3, b2, b4),
                system.displayBookings(max, BookingSystem.BY_DATE, BookingSystem.BY_DESK, BookingSystem.BY_DURATION));
        assertEquals(List.of(b3, b1, b2, b5, b4), system.displayBookings(max, BookingSystem.BY_DESK, BookingSystem.BY_BEGIN));
        assertEquals(List.of(b1, b5, b2, b3, b4), system.displayBookings(max, BookingSystem.BY_DATE, BookingSystem.BY_BEGIN));
    }

    @Test
    @DisplayName("4 filterBookings (2 P.)")
    void filter() {
        Booking mon3h = booking(max, 1, "08:00", "11:00", 0);
        Booking tue1h = booking(lea, 1, "08:00", "09:00", 1);
        Booking wed2h = booking(ali, 2, "08:00", "10:00", 2);
        Booking thu3h = booking(max, 1, "08:00", "11:00", 3);
        Booking fri5h = booking(lea, 3, "08:00", "13:00", 4);
        Booking sat3h = booking(ali, 1, "08:00", "11:00", 5);
        Booking fri6h = booking(max, 2, "08:00", "14:00", 4);
        for (Booking b : List.of(mon3h, tue1h, wed2h, thu3h, fri5h, sat3h, fri6h)) {
            assertTrue(system.addBooking(b.getStudent(), b));
        }
        system.filterBookings();
        assertEquals(Set.of(mon3h, wed2h, fri5h), new HashSet<>(system.getFilteredBookings()));
        assertEquals(Set.of(tue1h, thu3h, sat3h, fri6h), new HashSet<>(system.getOtherBookings()));
    }

    @Test
    @DisplayName("5 canFitGroup (1 P.)")
    void canFitGroup() {
        system.addBooking(max, booking(max, 1, "10:00", "12:00", 0));
        LocalTime begin = LocalTime.of(11, 0);
        LocalTime end = LocalTime.of(13, 0);
        assertTrue(system.canFitGroup(2, begin, end, MON), "exactly two desks are free");
        assertFalse(system.canFitGroup(3, begin, end, MON));
        assertTrue(system.canFitGroup(3, begin, end, MON.plusDays(1)), "on Tuesday all desks are free");
        assertTrue(system.canFitGroup(3, LocalTime.of(12, 0), LocalTime.of(13, 0), MON));
    }
}
