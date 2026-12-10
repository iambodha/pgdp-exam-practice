package pgdp.artemis.domain;

/** The current result of one participant in one exercise. There is at most one per participant and exercise. */
public class Result {
    private final Exercise exercise;
    private final User participant;
    private final double points;

    public Result(Exercise exercise, User participant, double points) {
        this.exercise = exercise;
        this.participant = participant;
        this.points = points;
    }

    public Exercise getExercise() {
        return exercise;
    }

    public User getParticipant() {
        return participant;
    }

    public double getPoints() {
        return points;
    }
}
