# Exam 3 · Task 1 · Threads (15 P.)

`./gradlew :threads:test` · code in `src/pgdp/threads/Manager.java`

A `Manager` runs pieces of work (suppliers) in threads and combines their results. Use the given helpers:

- **`SupplierJob<T>`** is a `Runnable` that runs a `Supplier<T>`. Start it in a `Thread`. Afterwards, `getResult()` returns the supplier's result and `isDone()` returns `true`.
- **`InterruptableSupplier<T>`** is like a `Supplier<T>`, but its `get()` may throw an `InterruptedException`.
- The attribute **`semaphore`** of `Manager` starts with 0 permits.

## Processing data

1. **supplyAndProcessSequentially (1 P.):** gets a `Supplier<T>` and a `Function<T, U>`. Runs the supplier and returns the function applied to its result, all in the current thread.
2. **supplyAndProcessWithThreads (2 P.):** same result, but the supplier runs in its own thread. **After that thread has terminated**, the function processes the result in a second, separate thread. Return the function's result.

## Combined data

3. **getSupplierJobs (1 P.):** turns a `List<Supplier<U>>` into a list of matching `SupplierJob`s. Don't run them yet.
4. **executeAllToCompletion (2 P.):** runs all given jobs **in parallel**, each in its own thread. Only returns when all jobs have finished.
5. **afterAll (2 P.):** gets a `List<Supplier<U>>` and a combinator `Function<List<U>, T>`. Runs all suppliers in parallel and returns the combinator applied to the list of results, in the order of the suppliers.

## First result

6. **wrapWithRelease (3 P.):** gets an `InterruptableSupplier<T>` and returns a `Supplier<T>` that does the same work but also **releases the `semaphore`** once it ends, so a thread waiting for it can continue at the right moment. If the work is interrupted, the supplier returns `null`. It must still release the semaphore in that case.
7. **getNotifyingJobs (1 P.):** turns a list of `InterruptableSupplier<T>` into a list of `SupplierJob`s that can notify a waiting thread. Use `wrapWithRelease`.
8. **getFirst (3 P.):** runs all given suppliers at the same time and returns the result of the one that **finishes first**. All other jobs are stopped (interrupted), and the method only returns once **every** job has terminated.

*Tip: `semaphore.acquire()` waits until some job has released it. `thread.interrupt()` makes a `Thread.sleep` inside the job throw an `InterruptedException`.*
