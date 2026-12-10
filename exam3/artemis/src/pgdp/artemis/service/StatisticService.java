package pgdp.artemis.service;

import java.util.List;
import java.util.Map;
import java.util.Set;
import pgdp.artemis.Artemis;
import pgdp.artemis.domain.Course;
import pgdp.artemis.domain.Exercise;
import pgdp.artemis.domain.ProgrammingLanguage;
import pgdp.artemis.domain.User;

/** Streams only: a single for, while or do loop anywhere in this file gives 0 points for the whole task. */
public class StatisticService {
    private final Artemis artemis;

    public StatisticService(Artemis artemis) {
        this.artemis = artemis;
    }

    public Set<Course> getCurrentlyActiveCourses() {
        throw new UnsupportedOperationException("TODO: getCurrentlyActiveCourses");
    }

    public Set<User> getInstructorsOfCourses(Set<Course> courses) {
        throw new UnsupportedOperationException("TODO: getInstructorsOfCourses");
    }

    public Set<Course> getCoursesWithAtLeastXStudents(int x) {
        throw new UnsupportedOperationException("TODO: getCoursesWithAtLeastXStudents");
    }

    public List<Course> getXBiggestCourses(int x) {
        throw new UnsupportedOperationException("TODO: getXBiggestCourses");
    }

    public double getAllPointsOfUser(String login) {
        throw new UnsupportedOperationException("TODO: getAllPointsOfUser");
    }

    public Set<Exercise> getExercisesForStudent(String login) {
        throw new UnsupportedOperationException("TODO: getExercisesForStudent");
    }

    public double getAverageScoreOfStudent(String login) {
        throw new UnsupportedOperationException("TODO: getAverageScoreOfStudent");
    }

    public Map<ProgrammingLanguage, Integer> getStudentProgrammingParticipationsPerLanguage(String login) {
        throw new UnsupportedOperationException("TODO: getStudentProgrammingParticipationsPerLanguage");
    }

    public Map<User, List<Exercise>> getExercisesPerInstructor() {
        throw new UnsupportedOperationException("TODO: getExercisesPerInstructor");
    }
}
