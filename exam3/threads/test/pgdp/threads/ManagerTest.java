package pgdp.threads;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(10)
@DisplayName("Exam 3 · Task 1 · Threads (15 P.)")
class ManagerTest {
    private final Manager manager = new Manager();

    private static Supplier<Integer> slow(int value, long millis) {
        return () -> {
            try {
                Thread.sleep(millis);
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
            return value;
        };
    }

    @Test
    @DisplayName("1 supplyAndProcessSequentially (1 P.)")
    void sequential() {
        assertEquals("21", manager.supplyAndProcessSequentially(() -> 20, x -> String.valueOf(x + 1)));
    }

    @Test
    @DisplayName("2 supplyAndProcessWithThreads uses two other threads, one after the other (2 P.)")
    void withThreads() throws InterruptedException {
        Thread caller = Thread.currentThread();
        AtomicReference<Thread> supplierThread = new AtomicReference<>();
        AtomicReference<Thread> functionThread = new AtomicReference<>();
        AtomicBoolean supplierDone = new AtomicBoolean();
        String result = manager.supplyAndProcessWithThreads(() -> {
            supplierThread.set(Thread.currentThread());
            slow(0, 100).get();
            supplierDone.set(true);
            return 41;
        }, x -> {
            functionThread.set(Thread.currentThread());
            assertTrue(supplierDone.get(), "the function must only run after the supplier has finished");
            return "v" + (x + 1);
        });
        assertEquals("v42", result);
        assertNotNull(supplierThread.get());
        assertNotEquals(caller, supplierThread.get(), "the supplier must run in its own thread");
        assertNotEquals(caller, functionThread.get(), "the function must run in its own thread");
        assertNotEquals(supplierThread.get(), functionThread.get(), "the function must run in a second thread");
    }

    @Test
    @DisplayName("3 getSupplierJobs (1 P.)")
    void supplierJobs() {
        List<SupplierJob<Integer>> jobs = manager.getSupplierJobs(List.of(() -> 1, () -> 2, () -> 3));
        assertEquals(3, jobs.size());
        for (int i = 0; i < 3; i++) {
            assertFalse(jobs.get(i).isDone(), "the jobs must not run yet");
            jobs.get(i).run();
            assertEquals(i + 1, jobs.get(i).getResult());
        }
    }

    @Test
    @DisplayName("4 executeAllToCompletion runs all jobs in parallel and waits (2 P.)")
    void executeAll() throws InterruptedException {
        List<SupplierJob<Integer>> jobs = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            jobs.add(new SupplierJob<>(slow(i, 300)));
        }
        long start = System.nanoTime();
        manager.executeAllToCompletion(jobs);
        long millis = (System.nanoTime() - start) / 1_000_000;
        for (int i = 0; i < 6; i++) {
            assertTrue(jobs.get(i).isDone(), "all jobs must be finished when the method returns");
            assertEquals(i, jobs.get(i).getResult());
        }
        assertTrue(millis < 1200, "6 jobs of 300 ms took " + millis + " ms, so they did not run in parallel");
    }

    @Test
    @DisplayName("5 afterAll combines the results in order (2 P.)")
    void afterAll() throws InterruptedException {
        long start = System.nanoTime();
        String combined = manager.afterAll(List.of(slow(1, 300), slow(2, 100), slow(3, 200)),
                list -> list.toString());
        long millis = (System.nanoTime() - start) / 1_000_000;
        assertEquals("[1, 2, 3]", combined);
        assertTrue(millis < 550, "afterAll took " + millis + " ms, so the suppliers did not run in parallel");
    }

    @Test
    @DisplayName("6 wrapWithRelease returns the result and releases the semaphore (1.5 P.)")
    void wrapNotInterrupted() {
        int before = manager.semaphore().availablePermits();
        Supplier<String> wrapped = manager.wrapWithRelease(() -> "fish");
        assertEquals(before, manager.semaphore().availablePermits(), "wrapping alone must not release anything");
        assertEquals("fish", wrapped.get());
        assertEquals(before + 1, manager.semaphore().availablePermits());
    }

    @Test
    @DisplayName("6 wrapWithRelease returns null when interrupted, and still releases (1.5 P.)")
    void wrapInterrupted() {
        int before = manager.semaphore().availablePermits();
        Supplier<String> wrapped = manager.wrapWithRelease(() -> {
            throw new InterruptedException();
        });
        assertNull(wrapped.get());
        assertEquals(before + 1, manager.semaphore().availablePermits());
    }

    @Test
    @DisplayName("7 getNotifyingJobs (1 P.)")
    void notifyingJobs() {
        int before = manager.semaphore().availablePermits();
        List<SupplierJob<Integer>> jobs = manager.getNotifyingJobs(List.of(() -> 4, () -> 5));
        assertEquals(2, jobs.size());
        jobs.forEach(SupplierJob::run);
        assertEquals(4, jobs.get(0).getResult());
        assertEquals(5, jobs.get(1).getResult());
        assertEquals(before + 2, manager.semaphore().availablePermits(), "every job must release the semaphore");
    }

    private static InterruptableSupplier<String> job(String value, long millis, AtomicInteger finished, AtomicInteger completed) {
        return () -> {
            try {
                Thread.sleep(millis);
                completed.incrementAndGet();
                return value;
            } finally {
                finished.incrementAndGet();
            }
        };
    }

    @Test
    @DisplayName("8 getFirst returns the result of the fastest job (1.5 P.)")
    void getFirstResult() throws InterruptedException {
        AtomicInteger finished = new AtomicInteger();
        AtomicInteger completed = new AtomicInteger();
        long start = System.nanoTime();
        String first = manager.getFirst(List.of(
                job("slow", 4000, finished, completed), job("fast", 100, finished, completed), job("slower", 5000, finished, completed)));
        long millis = (System.nanoTime() - start) / 1_000_000;
        assertEquals("fast", first);
        assertTrue(millis < 2000, "getFirst took " + millis + " ms; it must not wait for the slow jobs");
    }

    @Test
    @DisplayName("8 getFirst stops the other jobs and waits until all have ended (1.5 P.)")
    void getFirstStopsOthers() throws InterruptedException {
        AtomicInteger finished = new AtomicInteger();
        AtomicInteger completed = new AtomicInteger();
        manager.getFirst(List.of(
                job("a", 3000, finished, completed), job("b", 3000, finished, completed),
                job("c", 50, finished, completed), job("d", 3000, finished, completed)));
        assertEquals(4, finished.get(), "getFirst may only return once every job has ended");
        assertEquals(1, completed.get(), "the other jobs must be interrupted, not finished");
    }
}
