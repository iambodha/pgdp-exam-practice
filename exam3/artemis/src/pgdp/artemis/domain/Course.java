package pgdp.artemis.domain;

import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;

public class Course {
    private final String name;
    private final ZonedDateTime startDate;
    private final ZonedDateTime endDate;
    private final Set<User> instructors = new HashSet<>();
    private final Set<User> students = new HashSet<>();
    private final Set<Exercise> exercises = new HashSet<>();

    public Course(String name, ZonedDateTime startDate, ZonedDateTime endDate) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getName() {
        return name;
    }

    public ZonedDateTime getStartDate() {
        return startDate;
    }

    public ZonedDateTime getEndDate() {
        return endDate;
    }

    public Set<User> getInstructors() {
        return instructors;
    }

    public Set<User> getStudents() {
        return students;
    }

    public Set<Exercise> getExercises() {
        return exercises;
    }

    @Override
    public String toString() {
        return name;
    }
}
