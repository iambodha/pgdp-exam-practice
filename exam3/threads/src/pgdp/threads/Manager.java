package pgdp.threads;

import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.function.Function;
import java.util.function.Supplier;

public class Manager {
    // Released once by every job created with wrapWithRelease.
    private final Semaphore semaphore = new Semaphore(0);

    // 1
    public <T, U> U supplyAndProcessSequentially(Supplier<T> supplier, Function<T, U> function) {
        throw new UnsupportedOperationException("TODO: supplyAndProcessSequentially");
    }

    // 2
    public <T, U> U supplyAndProcessWithThreads(Supplier<T> supplier, Function<T, U> function) throws InterruptedException {
        throw new UnsupportedOperationException("TODO: supplyAndProcessWithThreads");
    }

    // 3
    public <U> List<SupplierJob<U>> getSupplierJobs(List<Supplier<U>> suppliers) {
        throw new UnsupportedOperationException("TODO: getSupplierJobs");
    }

    // 4
    public <U> void executeAllToCompletion(List<SupplierJob<U>> jobs) throws InterruptedException {
        throw new UnsupportedOperationException("TODO: executeAllToCompletion");
    }

    // 5
    public <U, T> T afterAll(List<Supplier<U>> suppliers, Function<List<U>, T> combinator) throws InterruptedException {
        throw new UnsupportedOperationException("TODO: afterAll");
    }

    // 6
    public <T> Supplier<T> wrapWithRelease(InterruptableSupplier<T> supplier) {
        throw new UnsupportedOperationException("TODO: wrapWithRelease");
    }

    // 7
    public <T> List<SupplierJob<T>> getNotifyingJobs(List<InterruptableSupplier<T>> suppliers) {
        throw new UnsupportedOperationException("TODO: getNotifyingJobs");
    }

    // 8
    public <T> T getFirst(List<InterruptableSupplier<T>> suppliers) throws InterruptedException {
        throw new UnsupportedOperationException("TODO: getFirst");
    }

    Semaphore semaphore() {
        return semaphore;
    }
}
