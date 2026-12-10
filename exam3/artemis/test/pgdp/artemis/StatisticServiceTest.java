package pgdp.artemis;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static pgdp.artemis.domain.ProgrammingLanguage.JAVA;
import static pgdp.artemis.domain.ProgrammingLanguage.PYTHON;
import static pgdp.artemis.domain.ProgrammingLanguage.RUST;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pgdp.artemis.domain.Course;
import pgdp.artemis.domain.Exercise;
import pgdp.artemis.domain.ProgrammingExercise;
import pgdp.artemis.domain.QuizExercise;
import pgdp.artemis.domain.Result;
import pgdp.artemis.domain.User;
import pgdp.artemis.service.StatisticService;

@DisplayName("Exam 3 · Task 3 · Artemis (15 P.)")
class StatisticServiceTest {
    private static final double EPS = 1e-9;

    private Artemis artemis;
    private StatisticService service;
    private User alice, bob, carol, dave, eve;
    private Course eidi, pgdp, old, future;
    private Exercise e1, e2, e3, e4, e5, e6;

    @BeforeEach
    void setUp() {
        String code;
        try {
            code = Files.readString(Path.of("src/pgdp/artemis/service/StatisticService.java"));
        } catch (IOException e) {
            throw new AssertionError(e);
        }
        String withoutComments = code.replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "");
        assertFalse(Pattern.compile("\\b(for|while|do)\\b").matcher(withoutComments).find(),
                "StatisticService must only use streams: no for, while or do loops (0 points otherwise)");

        artemis = new Artemis();
        service = artemis.getStatisticService();
        alice = user("alice");
        bob = user("bob");
        carol = user("carol");
        dave = user("dave");
        eve = user("eve");

        ZonedDateTime now = ZonedDateTime.now();
        eidi = course("EIDI", now.minusDays(30), now.plusDays(30));
        pgdp = course("PGDP", now.minusDays(10), now.plusDays(60));
        old = course("OLD", now.minusDays(200), now.minusDays(100));
        future = course("FUTURE", now.plusDays(10), now.plusDays(100));

        e1 = new ProgrammingExercise("e1", 10, JAVA);
        e2 = new QuizExercise("e2", 5);
        e3 = new ProgrammingExercise("e3", 20, PYTHON);
        e4 = new ProgrammingExercise("e4", 10, JAVA);
        e5 = new QuizExercise("e5", 4);
        e6 = new ProgrammingExercise("e6", 8, RUST);
        artemis.getExercises().addAll(List.of(e1, e2, e3, e4, e5, e6));

        eidi.getInstructors().add(carol);
        eidi.getStudents().addAll(List.of(alice, bob));
        eidi.getExercises().addAll(List.of(e1, e2, e3));
        pgdp.getInstructors().add(dave);
        pgdp.getStudents().addAll(List.of(alice, carol));
        pgdp.getExercises().addAll(List.of(e4, e5));
        old.getInstructors().add(dave);
        old.getStudents().add(bob);
        old.getExercises().add(e6);
        future.getStudents().addAll(List.of(alice, bob, carol));

        result(e1, alice, 5);
        result(e2, alice, 5);
        result(e4, alice, 2.5);
        result(e1, bob, 10);
        result(e6, bob, 4);
        result(e1, carol, 3);
        result(e4, carol, 7);
    }

    private User user(String login) {
        User u = new User(login, login, "Pinguin", login + "@tum.de", "https://example.org/" + login + ".png");
        artemis.getUsers().add(u);
        return u;
    }

    private Course course(String name, ZonedDateTime start, ZonedDateTime end) {
        Course c = new Course(name, start, end);
        artemis.getCourses().add(c);
        return c;
    }

    private void result(Exercise e, User u, double points) {
        artemis.getResults().add(new Result(e, u, points));
    }

    @Test
    @DisplayName("1 getCurrentlyActiveCourses (1.5 P.)")
    void activeCourses() {
        assertEquals(Set.of(eidi, pgdp), service.getCurrentlyActiveCourses());
    }

    @Test
    @DisplayName("2 getInstructorsOfCourses (1.5 P.)")
    void instructors() {
        assertEquals(Set.of(carol, dave), service.getInstructorsOfCourses(Set.of(eidi, old)));
        assertEquals(Set.of(dave), service.getInstructorsOfCourses(Set.of(pgdp, old)));
        assertTrue(service.getInstructorsOfCourses(Set.of(future)).isEmpty());
    }

    @Test
    @DisplayName("3 getCoursesWithAtLeastXStudents (1.5 P.)")
    void atLeastX() {
        assertEquals(Set.of(eidi, pgdp, future), service.getCoursesWithAtLeastXStudents(2));
        assertEquals(Set.of(future), service.getCoursesWithAtLeastXStudents(3));
        assertEquals(Set.of(eidi, pgdp, old, future), service.getCoursesWithAtLeastXStudents(0));
        assertTrue(service.getCoursesWithAtLeastXStudents(4).isEmpty());
    }

    @Test
    @DisplayName("4 getXBiggestCourses (2 P.)")
    void biggest() {
        List<Course> two = service.getXBiggestCourses(2);
        assertEquals(2, two.size());
        assertEquals(future, two.get(0));
        assertTrue(Set.of(eidi, pgdp).contains(two.get(1)));
        List<Course> all = service.getXBiggestCourses(10);
        assertEquals(List.of(3, 2, 2, 1), all.stream().map(c -> c.getStudents().size()).toList());
        assertTrue(service.getXBiggestCourses(0).isEmpty());
    }

    @Test
    @DisplayName("5 getAllPointsOfUser (1.5 P.)")
    void allPoints() {
        assertEquals(12.5, service.getAllPointsOfUser("alice"), EPS);
        assertEquals(10, service.getAllPointsOfUser("carol"), EPS, "results as an instructor count too");
        assertEquals(0, service.getAllPointsOfUser("eve"), EPS);
        assertEquals(0, service.getAllPointsOfUser("nobody"), EPS);
    }

    @Test
    @DisplayName("6 getExercisesForStudent (1 P.)")
    void exercisesForStudent() {
        assertEquals(Set.of(e1, e2, e3, e4, e5), service.getExercisesForStudent("alice"));
        assertEquals(Set.of(e4, e5), service.getExercisesForStudent("carol"), "only courses where carol is a student");
        assertTrue(service.getExercisesForStudent("dave").isEmpty());
    }

    @Test
    @DisplayName("7 getAverageScoreOfStudent (2 P.)")
    void averageScore() {
        assertEquals(0.35, service.getAverageScoreOfStudent("alice"), EPS, "missing results count as 0");
        assertEquals(0.375, service.getAverageScoreOfStudent("bob"), EPS);
        assertEquals(0.35, service.getAverageScoreOfStudent("carol"), EPS, "only courses where carol is a student");
        assertEquals(0, service.getAverageScoreOfStudent("eve"), EPS);
        assertEquals(0, service.getAverageScoreOfStudent("nobody"), EPS);
    }

    @Test
    @DisplayName("8 getStudentProgrammingParticipationsPerLanguage (2 P.)")
    void perLanguage() {
        assertEquals(Map.of(JAVA, 2, PYTHON, 0), service.getStudentProgrammingParticipationsPerLanguage("alice"));
        assertEquals(Map.of(JAVA, 1, PYTHON, 0, RUST, 1), service.getStudentProgrammingParticipationsPerLanguage("bob"));
        assertEquals(Map.of(JAVA, 1), service.getStudentProgrammingParticipationsPerLanguage("carol"));
        assertTrue(service.getStudentProgrammingParticipationsPerLanguage("eve").isEmpty());
    }

    @Test
    @DisplayName("9 getExercisesPerInstructor (2 P.)")
    void perInstructor() {
        Map<User, List<Exercise>> map = service.getExercisesPerInstructor();
        assertEquals(Set.of(carol, dave), map.keySet(), "only instructors are keys");
        Map<User, Set<Exercise>> asSets = map.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> new HashSet<>(e.getValue())));
        assertEquals(Map.of(carol, Set.of(e1, e2, e3), dave, Set.of(e4, e5, e6)), asSets);
        assertEquals(3, map.get(dave).size());
    }
}
