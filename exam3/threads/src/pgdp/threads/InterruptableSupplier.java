package pgdp.threads;

/** Given. Like a Supplier, but the work may be interrupted. */
@FunctionalInterface
public interface InterruptableSupplier<T> {
    T get() throws InterruptedException;
}
