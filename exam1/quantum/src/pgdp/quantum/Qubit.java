package pgdp.quantum;

public class Qubit {
    // TODO: add the attributes from the UML diagram.

    public Qubit(ComplexNumber alpha, ComplexNumber beta) {
        // TODO
    }

    public ComplexNumber getAlpha() {
        throw new UnsupportedOperationException("TODO: getAlpha");
    }

    public ComplexNumber getBeta() {
        throw new UnsupportedOperationException("TODO: getBeta");
    }

    @Override
    public String toString() {
        return getAlpha() + " |0> + " + getBeta() + " |1>";
    }
}
