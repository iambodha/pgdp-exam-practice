# Exam 1 · Task 1 · QuanTUM (10 P.)

`./gradlew :quantum:test` · code in `src/pgdp/quantum/`

Complete three classes for a tiny quantum computer. Follow the UML diagrams: every attribute is `private`. The getters, constructors and `toString` methods are already declared.

## 1. ComplexNumber

```
ComplexNumber
- real : double
- imaginary : double
+ add(ComplexNumber) : ComplexNumber
+ multiply(ComplexNumber) : ComplexNumber
```

A complex number z = a + bi has a real part a (`real`) and an imaginary part b (`imaginary`).

- **Addition** adds the real parts and the imaginary parts separately: (a₁ + b₁i) + (a₂ + b₂i) = (a₁ + a₂) + (b₁ + b₂)i
- **Multiplication:** (a₁ + b₁i) · (a₂ + b₂i) = (a₁a₂ − b₁b₂) + (a₁b₂ + b₁a₂)i

Both methods combine the number they are called on with the argument and return a **new** `ComplexNumber`. Neither input changes.

```java
ComplexNumber a = new ComplexNumber(2, -7);
ComplexNumber b = new ComplexNumber(3, 5);
a.add(b);       // 5.0 + -2.0i
a.multiply(b);  // 41.0 + -11.0i
```

## 2. Qubit

```
Qubit
- alpha : ComplexNumber
- beta : ComplexNumber
+ getAlpha() : ComplexNumber
+ getBeta() : ComplexNumber
```

A qubit |ψ⟩ = α|0⟩ + β|1⟩ is stored as its two complex coefficients. The getters return the stored objects.

## 3. Gate

```
Gate
- a, b, c, d : ComplexNumber
+ apply(Qubit) : Qubit
```

A gate is a complex 2×2 matrix G = (a b / c d). Applying it to a qubit multiplies the matrix with the vector (α, β):

G|ψ⟩ = (a·α + b·β)|0⟩ + (c·α + d·β)|1⟩

`apply` returns a **new** qubit.

```java
Gate gate = new Gate(new ComplexNumber(2, -7), new ComplexNumber(3, 5),
                     new ComplexNumber(5, -3), new ComplexNumber(7, 1));
Qubit q = new Qubit(new ComplexNumber(3, 1), new ComplexNumber(2, 4));
gate.apply(q);  // alpha = -1.0 + 3.0i, beta = 28.0 + 26.0i
```
