package pgdp.quantum;

/** Not graded. Use it to try your classes by hand. */
public class Main {
    public static void main(String[] args) {
        ComplexNumber a = new ComplexNumber(2, -7);
        ComplexNumber b = new ComplexNumber(3, 5);
        System.out.println(a.add(b));      // 5.0 + -2.0i
        System.out.println(a.multiply(b)); // 41.0 + -11.0i

        Gate gate = new Gate(a, b, new ComplexNumber(5, -3), new ComplexNumber(7, 1));
        Qubit qubit = new Qubit(new ComplexNumber(3, 1), new ComplexNumber(2, 4));
        System.out.println(gate.apply(qubit)); // -1.0 + 3.0i |0> + 28.0 + 26.0i |1>
    }
}
