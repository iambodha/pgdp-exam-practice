package pgdp.quantum;

public class Gate {
    private final ComplexNumber a;
    private final ComplexNumber b;
    private final ComplexNumber c;
    private final ComplexNumber d;

    public Gate(ComplexNumber a, ComplexNumber b, ComplexNumber c, ComplexNumber d) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }

    public Qubit apply(Qubit qubit) {
        ComplexNumber alpha = qubit.getAlpha();
        ComplexNumber beta = qubit.getBeta();
        return new Qubit(a.multiply(alpha).add(b.multiply(beta)), c.multiply(alpha).add(d.multiply(beta)));
    }
}
