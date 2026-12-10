package pgdp.quantum;

public class Qubit {
    private final ComplexNumber alpha;
    private final ComplexNumber beta;

    public Qubit(ComplexNumber alpha, ComplexNumber beta) {
        this.alpha = alpha;
        this.beta = beta;
    }

    public ComplexNumber getAlpha() {
        return alpha;
    }

    public ComplexNumber getBeta() {
        return beta;
    }

    @Override
    public String toString() {
        return getAlpha() + " |0> + " + getBeta() + " |1>";
    }
}
