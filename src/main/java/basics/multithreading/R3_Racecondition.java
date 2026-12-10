package basics.multithreading;

class Counter {
    int count = 0;

    void increment() {
        count++;
    }
}

/**
 * Race condition: two threads each call {@code count++} 1000 times. {@code ++} is not
 * atomic (read, add, write), so interleavings can lose updates and the final count may
 * be less than 2000 (e.g. the "Final Count: 1992" in the comment).
 *
 * <p>Fixes: {@code synchronized} (see {@link R_4RaceSolvedSyn}), or an
 * {@link java.util.concurrent.atomic.AtomicInteger}.
 */
public class R3_Racecondition {
    public static void main(String[] args) throws InterruptedException {
        Counter c = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) c.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) c.increment();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + c.count); // ❌ Not always 2000

        //Final Count: 1992
    }
}
