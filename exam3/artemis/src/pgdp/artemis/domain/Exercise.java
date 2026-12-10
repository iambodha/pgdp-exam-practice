package pgdp.artemis.domain;

public abstract class Exercise {
    private final String name;
    private final double maxPoints;

    protected Exercise(String name, double maxPoints) {
        this.name = name;
        this.maxPoints = maxPoints;
    }

    public String getName() {
        return name;
    }

    public double getMaxPoints() {
        return maxPoints;
    }

    @Override
    public String toString() {
        return name;
    }
}
