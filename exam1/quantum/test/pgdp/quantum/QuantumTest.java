package pgdp.quantum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("Exam 1 · Task 1 · QuanTUM (10 P.)")
class QuantumTest {
    private static final double EPS = 1e-9;

    private static void assertPrivateField(Class<?> type, String name, Class<?> fieldType) {
        try {
            Field f = type.getDeclaredField(name);
            assertEquals(fieldType, f.getType(), type.getSimpleName() + "." + name + " has the wrong type");
            assertTrue(Modifier.isPrivate(f.getModifiers()), type.getSimpleName() + "." + name + " must be private");
        } catch (NoSuchFieldException e) {
            fail("Attribute " + type.getSimpleName() + "." + name + " is missing");
        }
    }

    private static void assertComplex(double re, double im, ComplexNumber z) {
        assertEquals(re, z.getReal(), EPS, "real part");
        assertEquals(im, z.getImaginary(), EPS, "imaginary part");
    }

    @Test
    @DisplayName("ComplexNumber structure (1 P.)")
    void complexStructure() {
        assertPrivateField(ComplexNumber.class, "real", double.class);
        assertPrivateField(ComplexNumber.class, "imaginary", double.class);
    }

    @Test
    @DisplayName("ComplexNumber constructor and getters (0.5 P.)")
    void complexConstructor() {
        assertComplex(1.5, -2.25, new ComplexNumber(1.5, -2.25));
    }

    @Test
    @DisplayName("ComplexNumber add (1 P.)")
    void add() {
        assertComplex(5, -2, new ComplexNumber(2, -7).add(new ComplexNumber(3, 5)));
        assertComplex(0, 0, new ComplexNumber(-1.5, 4).add(new ComplexNumber(1.5, -4)));
    }

    @Test
    @DisplayName("ComplexNumber multiply (2 P.)")
    void multiply() {
        assertComplex(41, -11, new ComplexNumber(2, -7).multiply(new ComplexNumber(3, 5)));
        assertComplex(-1, 0, new ComplexNumber(0, 1).multiply(new ComplexNumber(0, 1)));
        assertComplex(6, 0, new ComplexNumber(2, 0).multiply(new ComplexNumber(3, 0)));
    }

    @Test
    @DisplayName("add and multiply return new numbers and change nothing (0.5 P.)")
    void immutable() {
        ComplexNumber a = new ComplexNumber(2, -7);
        ComplexNumber b = new ComplexNumber(3, 5);
        assertNotSame(a, a.add(b));
        assertNotSame(a, a.multiply(b));
        assertComplex(2, -7, a);
        assertComplex(3, 5, b);
    }

    @Test
    @DisplayName("Qubit structure (1 P.)")
    void qubitStructure() {
        assertPrivateField(Qubit.class, "alpha", ComplexNumber.class);
        assertPrivateField(Qubit.class, "beta", ComplexNumber.class);
    }

    @Test
    @DisplayName("Qubit constructor and getters (0.5 P.)")
    void qubitGetters() {
        ComplexNumber alpha = new ComplexNumber(3, 1);
        ComplexNumber beta = new ComplexNumber(2, 4);
        Qubit q = new Qubit(alpha, beta);
        assertSame(alpha, q.getAlpha());
        assertSame(beta, q.getBeta());
    }

    @Test
    @DisplayName("Gate structure (1 P.)")
    void gateStructure() {
        for (String name : new String[] {"a", "b", "c", "d"}) {
            assertPrivateField(Gate.class, name, ComplexNumber.class);
        }
    }

    @Test
    @DisplayName("Gate constructor sets a, b, c, d (0.5 P.)")
    void gateConstructor() throws ReflectiveOperationException {
        ComplexNumber[] values = {
            new ComplexNumber(1, 0), new ComplexNumber(2, 0), new ComplexNumber(3, 0), new ComplexNumber(4, 0)
        };
        Gate gate = new Gate(values[0], values[1], values[2], values[3]);
        String[] names = {"a", "b", "c", "d"};
        for (int i = 0; i < 4; i++) {
            Field f = Gate.class.getDeclaredField(names[i]);
            f.setAccessible(true);
            assertSame(values[i], f.get(gate), "Gate." + names[i]);
        }
    }

    @Test
    @DisplayName("Gate apply (2 P.)")
    void apply() {
        Gate gate = new Gate(new ComplexNumber(2, -7), new ComplexNumber(3, 5),
                new ComplexNumber(5, -3), new ComplexNumber(7, 1));
        Qubit result = gate.apply(new Qubit(new ComplexNumber(3, 1), new ComplexNumber(2, 4)));
        assertComplex(-1, 3, result.getAlpha());
        assertComplex(28, 26, result.getBeta());

        Gate notGate = new Gate(new ComplexNumber(0, 0), new ComplexNumber(1, 0),
                new ComplexNumber(1, 0), new ComplexNumber(0, 0));
        Qubit flipped = notGate.apply(new Qubit(new ComplexNumber(1, 0), new ComplexNumber(0, 0)));
        assertComplex(0, 0, flipped.getAlpha());
        assertComplex(1, 0, flipped.getBeta());
    }
}
