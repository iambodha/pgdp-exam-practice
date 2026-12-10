package pgdp.antarktis;

/** A huddle (Pinguinhaufen). There must be exactly one huddle for all penguins. */
public class Huddle {
    private int size;

    Huddle() {
    }

    public int getSize() {
        return size;
    }

    void increment() {
        size++;
    }

    void decrement() {
        size--;
    }
}
