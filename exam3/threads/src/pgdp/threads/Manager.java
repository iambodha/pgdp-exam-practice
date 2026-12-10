package pgdp.threads;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;
import java.util.function.Function;
import java.util.function.Supplier;

public class Manager {
    // Released once by every job created with wrapWithRelease.
    private final Semaphore semaphore = new Semaphore(0);

    // 1
    public <T, U> U supplyAndProcessSequentially(Supplier<T> supplier, Function<T, U> function) {
        return function.apply(supplier.get());
    }

    // 2
    public <T, U> U supplyAndProcessWithThreads(Supplier<T> supplier, Function<T, U> function) throws InterruptedException {
        SupplierJob<T> supply = new SupplierJob<>(supplier);
        Thread first = new Thread(supply);
        first.start();
        first.join();
        SupplierJob<U> process = new SupplierJob<>(() -> function.apply(supply.getResult()));
        Thread second = new Thread(process);
        second.start();
        second.join();
        return process.getResult();
    }

    // 3
    public <U> List<SupplierJob<U>> getSupplierJobs(List<Supplier<U>> suppliers) {
        List<SupplierJob<U>> jobs = new ArrayList<>();
        for (Supplier<U> s : suppliers) {
            jobs.add(new SupplierJob<>(s));
        }
        return jobs;
    }

    // 4
    public <U> void executeAllToCompletion(List<SupplierJob<U>> jobs) throws InterruptedException {
        List<Thread> threads = new ArrayList<>();
        for (SupplierJob<U> job : jobs) {
            Thread t = new Thread(job);
            threads.add(t);
            t.start();
        }
        for (Thread t : threads) {
            t.join();
        }
    }

    // 5
    public <U, T> T afterAll(List<Supplier<U>> suppliers, Function<List<U>, T> combinator) throws InterruptedException {
        List<SupplierJob<U>> jobs = getSupplierJobs(suppliers);
        executeAllToCompletion(jobs);
        List<U> results = new ArrayList<>();
        for (SupplierJob<U> job : jobs) {
            results.add(job.getResult());
        }
        return combinator.apply(results);
    }

    // 6
    public <T> Supplier<T> wrapWithRelease(InterruptableSupplier<T> supplier) {
        return () -> {
            try {
                return supplier.get();
            } catch (InterruptedException e) {
                return null;
            } finally {
                semaphore.release();
            }
        };
    }

    // 7
    public <T> List<SupplierJob<T>> getNotifyingJobs(List<InterruptableSupplier<T>> suppliers) {
        List<SupplierJob<T>> jobs = new ArrayList<>();
        for (InterruptableSupplier<T> s : suppliers) {
            jobs.add(new SupplierJob<>(wrapWithRelease(s)));
        }
        return jobs;
    }

    // 8
    public <T> T getFirst(List<InterruptableSupplier<T>> suppliers) throws InterruptedException {
        semaphore.drainPermits();
        List<SupplierJob<T>> jobs = getNotifyingJobs(suppliers);
        List<Thread> threads = new ArrayList<>();
        for (SupplierJob<T> job : jobs) {
            Thread t = new Thread(job);
            threads.add(t);
            t.start();
        }
        semaphore.acquire();
        for (Thread t : threads) {
            t.interrupt();
        }
        for (Thread t : threads) {
            t.join();
        }
        for (SupplierJob<T> job : jobs) {
            if (job.getResult() != null) {
                return job.getResult();
            }
        }
        return null;
    }

    Semaphore semaphore() {
        return semaphore;
    }
}
