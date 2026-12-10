package pgdp.artemis.service;

import java.time.ZonedDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import pgdp.artemis.Artemis;
import pgdp.artemis.domain.Course;
import pgdp.artemis.domain.Exercise;
import pgdp.artemis.domain.ProgrammingExercise;
import pgdp.artemis.domain.ProgrammingLanguage;
import pgdp.artemis.domain.Result;
import pgdp.artemis.domain.User;

/** Streams only: a single for, while or do loop anywhere in this file gives 0 points for the whole task. */
public class StatisticService {
    private final Artemis artemis;

    public StatisticService(Artemis artemis) {
        this.artemis = artemis;
    }

    public Set<Course> getCurrentlyActiveCourses() {
        ZonedDateTime now = ZonedDateTime.now();
        return artemis.getCourses().stream()
                .filter(c -> c.getStartDate().isBefore(now) && c.getEndDate().isAfter(now))
                .collect(Collectors.toSet());
    }

    public Set<User> getInstructorsOfCourses(Set<Course> courses) {
        return courses.stream().flatMap(c -> c.getInstructors().stream()).collect(Collectors.toSet());
    }

    public Set<Course> getCoursesWithAtLeastXStudents(int x) {
        return artemis.getCourses().stream().filter(c -> c.getStudents().size() >= x).collect(Collectors.toSet());
    }

    public List<Course> getXBiggestCourses(int x) {
        return artemis.getCourses().stream()
                .sorted(Comparator.comparingInt((Course c) -> c.getStudents().size()).reversed())
                .limit(x)
                .toList();
    }

    public double getAllPointsOfUser(String login) {
        return artemis.getResults().stream()
                .filter(r -> r.getParticipant().getLogin().equals(login))
                .mapToDouble(Result::getPoints)
                .sum();
    }

    public Set<Exercise> getExercisesForStudent(String login) {
        return exercisesOfStudent(login).collect(Collectors.toSet());
    }

    public double getAverageScoreOfStudent(String login) {
        return findUser(login)
                .map(user -> exercisesOfStudent(login).distinct()
                        .mapToDouble(e -> pointsOf(user, e) / e.getMaxPoints())
                        .average()
                        .orElse(0))
                .orElse(0.0);
    }

    public Map<ProgrammingLanguage, Integer> getStudentProgrammingParticipationsPerLanguage(String login) {
        return exercisesOfStudent(login).distinct()
                .filter(e -> e instanceof ProgrammingExercise)
                .map(e -> (ProgrammingExercise) e)
                .collect(Collectors.toMap(ProgrammingExercise::getProgrammingLanguage,
                        e -> hasResult(login, e) ? 1 : 0, Integer::sum));
    }

    public Map<User, List<Exercise>> getExercisesPerInstructor() {
        return artemis.getCourses().stream()
                .flatMap(c -> c.getInstructors().stream().map(i -> Map.entry(i, c)))
                .collect(Collectors.groupingBy(Map.Entry::getKey,
                        Collectors.flatMapping(entry -> entry.getValue().getExercises().stream(), Collectors.toList())));
    }

    private Optional<User> findUser(String login) {
        return artemis.getUsers().stream().filter(u -> u.getLogin().equals(login)).findFirst();
    }

    private Stream<Exercise> exercisesOfStudent(String login) {
        return artemis.getCourses().stream()
                .filter(c -> c.getStudents().stream().anyMatch(u -> u.getLogin().equals(login)))
                .flatMap(c -> c.getExercises().stream());
    }

    private double pointsOf(User user, Exercise exercise) {
        return artemis.getResults().stream()
                .filter(r -> r.getParticipant() == user && r.getExercise() == exercise)
                .mapToDouble(Result::getPoints)
                .sum();
    }

    private boolean hasResult(String login, Exercise exercise) {
        return artemis.getResults().stream()
                .anyMatch(r -> r.getParticipant().getLogin().equals(login) && r.getExercise() == exercise);
    }
}
