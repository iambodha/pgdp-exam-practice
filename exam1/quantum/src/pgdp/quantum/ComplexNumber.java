package pgdp.quantum;

public class ComplexNumber {
    // TODO: add the attributes from the UML diagram.

    public ComplexNumber(double real, double imaginary) {
        // TODO
    }

    public double getReal() {
        throw new UnsupportedOperationException("TODO: getReal");
    }

    public double getImaginary() {
        throw new UnsupportedOperationException("TODO: getImaginary");
    }

    public ComplexNumber add(ComplexNumber other) {
        throw new UnsupportedOperationException("TODO: add");
    }

    public ComplexNumber multiply(ComplexNumber other) {
        throw new UnsupportedOperationException("TODO: multiply");
    }

    @Override
    public String toString() {
        return getReal() + " + " + getImaginary() + "i";
    }
}
