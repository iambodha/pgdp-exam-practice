package pgdp.threads;

import java.util.function.Supplier;

/** Given. A Runnable that runs a Supplier and remembers its result. Start it in a Thread. */
public class SupplierJob<T> implements Runnable {
    private final Supplier<T> supplier;
    private volatile T result;
    private volatile boolean done;

    public SupplierJob(Supplier<T> supplier) {
        this.supplier = supplier;
    }

    @Override
    public void run() {
        result = supplier.get();
        done = true;
    }

    /** The result of the supplier, or null if the job has not finished yet. */
    public T getResult() {
        return result;
    }

    /** True once run() has finished. */
    public boolean isDone() {
        return done;
    }
}
