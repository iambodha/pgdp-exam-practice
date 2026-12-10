package pgdp.debug;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BookingSystem {
    public static final Comparator<Booking> BY_DATE = Comparator.comparing(Booking::getDate);
    public static final Comparator<Booking> BY_DESK = Comparator.comparingInt(Booking::getDeskNumber);
    public static final Comparator<Booking> BY_DURATION = Comparator.comparingLong(Booking::getDurationMinutes);
    public static final Comparator<Booking> BY_BEGIN = Comparator.comparing(Booking::getBegin);

    private static final long MAX_BOOKING_MINUTES = 8 * 60;
    private static final long MAX_WEEKLY_MINUTES = 40 * 60;
    private static final int MAX_CANCELLATIONS = 2;

    private final List<Desk> desks;
    private final Map<Integer, List<Booking>> bookings = new HashMap<>();
    private final Map<Integer, Integer> cancellations = new HashMap<>();
    private final List<Booking> filteredBookings = new ArrayList<>();
    private final List<Booking> otherBookings = new ArrayList<>();

    // No bugs in here.
    public BookingSystem(List<Desk> desks) {
        this.desks = desks;
    }

    public boolean addBooking(Student student, Booking newBooking) {
        if (getDeskByNumber(newBooking.getDeskNumber()) == null) {
            return false;
        }
        long minutes = newBooking.getDurationMinutes();
        if (minutes > MAX_BOOKING_MINUTES) {
            return false;
        }
        long weekly = 0;
        for (Booking b : bookings.getOrDefault(student.getId(), List.of())) {
            weekly += b.getDurationMinutes();
            if (overlaps(b, newBooking)) {
                return false;
            }
        }
        if (weekly + minutes > MAX_WEEKLY_MINUTES) {
            return false;
        }
        for (List<Booking> list : bookings.values()) {
            for (Booking b : list) {
                if (b.getDeskNumber() == newBooking.getDeskNumber() && overlaps(b, newBooking)) {
                    return false;
                }
            }
        }
        bookings.computeIfAbsent(student.getId(), id -> new ArrayList<>()).add(newBooking);
        return true;
    }

    public boolean removeBooking(Student student, Booking booking) {
        List<Booking> list = bookings.get(student.getId());
        if (list == null || !list.contains(booking)) {
            return false;
        }
        int cancelled = cancellations.getOrDefault(student.getId(), 0);
        if (cancelled >= MAX_CANCELLATIONS) {
            return false;
        }
        list.remove(booking);
        cancellations.put(student.getId(), cancelled + 1);
        return true;
    }

    @SafeVarargs
    public final List<Booking> displayBookings(Student student, Comparator<Booking>... comparator) {
        List<Booking> result = new ArrayList<>(bookings.getOrDefault(student.getId(), List.of()));
        Comparator<Booking> combined = comparator[0];
        for (int i = 1; i < comparator.length; i++) {
            combined = combined.thenComparing(comparator[i]);
        }
        result.sort(combined);
        return result;
    }

    public void filterBookings() {
        filteredBookings.clear();
        otherBookings.clear();
        for (List<Booking> list : bookings.values()) {
            for (Booking b : list) {
                LocalDate date = b.getDate();
                int day = date.getDayOfMonth();
                boolean rightDay = date.getYear() == 2025 && date.getMonthValue() == 1
                        && (day >= 13 && day <= 15 || day == 17);
                long minutes = b.getDurationMinutes();
                boolean rightLength = minutes >= 2 * 60 && minutes <= 5 * 60;
                if (rightDay && rightLength) {
                    filteredBookings.add(b);
                } else {
                    otherBookings.add(b);
                }
            }
        }
    }

    public boolean canFitGroup(int groupSize, LocalTime begin, LocalTime end, LocalDate date) {
        int free = 0;
        for (Desk desk : desks) {
            Booking wanted = new Booking(null, desk.getNumber(), begin, end, date);
            boolean taken = false;
            for (List<Booking> list : bookings.values()) {
                for (Booking b : list) {
                    if (b.getDeskNumber() == desk.getNumber() && overlaps(b, wanted)) {
                        taken = true;
                    }
                }
            }
            if (!taken) {
                free++;
            }
        }
        return free >= groupSize;
    }

    public List<Booking> getFilteredBookings() {
        return filteredBookings;
    }

    public List<Booking> getOtherBookings() {
        return otherBookings;
    }

    // No bugs in here.
    private static boolean overlaps(Booking a, Booking b) {
        return a.getDate().equals(b.getDate()) && a.getBegin().isBefore(b.getEnd()) && b.getBegin().isBefore(a.getEnd());
    }

    // No bugs in here.
    private Desk getDeskByNumber(int number) {
        for (Desk desk : desks) {
            if (desk.getNumber() == number) {
                return desk;
            }
        }
        return null;
    }
}
