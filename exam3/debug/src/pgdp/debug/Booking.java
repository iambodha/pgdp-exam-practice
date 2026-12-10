package pgdp.debug;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;

/** Given. Contains no bugs. The end of a booking is always later than its begin. */
public class Booking {
    private final Student student;
    private final int deskNumber;
    private final LocalTime begin;
    private final LocalTime end;
    private final LocalDate date;

    public Booking(Student student, int deskNumber, LocalTime begin, LocalTime end, LocalDate date) {
        this.student = student;
        this.deskNumber = deskNumber;
        this.begin = begin;
        this.end = end;
        this.date = date;
    }

    public Student getStudent() {
        return student;
    }

    public int getDeskNumber() {
        return deskNumber;
    }

    public LocalTime getBegin() {
        return begin;
    }

    public LocalTime getEnd() {
        return end;
    }

    public LocalDate getDate() {
        return date;
    }

    public long getDurationMinutes() {
        return Duration.between(begin, end).toMinutes();
    }

    @Override
    public String toString() {
        return "Booking{student=" + student + ", deskNumber=" + deskNumber + ", begin=" + begin + ", end=" + end
                + ", date=" + date + "}";
    }
}
