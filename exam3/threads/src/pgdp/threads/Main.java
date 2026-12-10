package pgdp.threads;

import java.util.List;

/** Not graded. Use it to try your methods by hand. */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Manager manager = new Manager();
        Integer processed = manager.supplyAndProcessWithThreads(() -> 20, x -> x + 1);
        System.out.println(processed); // 21

        InterruptableSupplier<String> slow = () -> {
            Thread.sleep(1000);
            return "slow";
        };
        InterruptableSupplier<String> fast = () -> {
            Thread.sleep(50);
            return "fast";
        };
        String first = manager.getFirst(List.of(slow, fast));
        System.out.println(first); // fast
    }
}
