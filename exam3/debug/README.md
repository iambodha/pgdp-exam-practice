# Exam 3 · Task 2 · Debug (10 P.)

`./gradlew :debug:test` · code in `src/pgdp/debug/BookingSystem.java`

The methods in `BookingSystem` are already implemented, but several contain bugs. Fix them so that each method works as described below. **Usually small changes are enough**, so don't rewrite the methods from scratch.

- Only look for bugs in `BookingSystem`. The constructor and the helpers `overlaps` and `getDeskByNumber` are correct and need no changes. So are `Student`, `Desk` and `Booking`.
- `test/pgdp/debug/BehaviorTest.java` is your own playground. It holds some test objects, but by far not every case your code has to handle. Add cases there to check your fixes. It is not graded.

A `BookingSystem` manages desk bookings for a library. The bookings of each student are stored in the `HashMap` `bookings`, keyed by the student's id. A `Booking` has a student, a desk number, a begin and end time (`LocalTime`) and a date (`LocalDate`). The end is always later than the begin. **Everything happens in the same week**, Monday 13 to Sunday 19 January 2025.

## 1. addBooking (3 P.)

`addBooking(Student student, Booking newBooking)` adds the booking to the student's list if all of these hold:

- the desk exists;
- the booking is **at most 8 hours** long;
- the student books **at most 40 hours per week** in total, including the new booking;
- the student has no other booking that overlaps it in time (on the same day);
- nobody else has booked the same desk at an overlapping time.

It returns `true` if the booking was added, and `false` otherwise.

## 2. removeBooking (2 P.)

`removeBooking(Student student, Booking booking)` removes the booking from the student's list if possible. Afterwards, the desk can be booked again. Each student may cancel **at most two** bookings per week. It returns `true` if the booking was removed, and `false` otherwise. A booking that does not exist cannot be removed and does not count as a cancellation.

## 3. displayBookings (2 P.)

`displayBookings(Student student, Comparator<Booking>... comparator)` returns the student's bookings as a sorted list. The order of the comparators sets the sort priority, and there is always at least one.

Example: `displayBookings(max, BY_DATE, BY_DESK, BY_DURATION)` sorts first by day, then by desk number, then by duration.

## 4. filterBookings (2 P.)

`filterBookings()` goes through all bookings in the system. Bookings on **13, 14, 15 or 17 January 2025** that last **at least 2 and at most 5 hours** go into `filteredBookings`. **All other** bookings go into `otherBookings`.

## 5. canFitGroup (1 P.)

`canFitGroup(int groupSize, LocalTime begin, LocalTime end, LocalDate date)` checks whether a group of `groupSize` students can find enough free desks so that each of them can book one for that time. You may assume the students have no bookings yet.
