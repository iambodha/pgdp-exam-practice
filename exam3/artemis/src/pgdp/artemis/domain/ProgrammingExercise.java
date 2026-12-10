package pgdp.artemis.domain;

public class ProgrammingExercise extends Exercise {
    private final ProgrammingLanguage programmingLanguage;

    public ProgrammingExercise(String name, double maxPoints, ProgrammingLanguage programmingLanguage) {
        super(name, maxPoints);
        this.programmingLanguage = programmingLanguage;
    }

    public ProgrammingLanguage getProgrammingLanguage() {
        return programmingLanguage;
    }
}
