package pgdp.artemis;

import java.util.HashSet;
import java.util.Set;
import pgdp.artemis.domain.Course;
import pgdp.artemis.domain.Exercise;
import pgdp.artemis.domain.Result;
import pgdp.artemis.domain.User;
import pgdp.artemis.service.StatisticService;

public class Artemis {
    private final Set<Course> courses = new HashSet<>();
    private final Set<Exercise> exercises = new HashSet<>();
    private final Set<Result> results = new HashSet<>();
    private final Set<User> users = new HashSet<>();
    private final StatisticService statisticService = new StatisticService(this);

    public Set<Course> getCourses() {
        return courses;
    }

    public Set<Exercise> getExercises() {
        return exercises;
    }

    public Set<Result> getResults() {
        return results;
    }

    public Set<User> getUsers() {
        return users;
    }

    public StatisticService getStatisticService() {
        return statisticService;
    }
}
