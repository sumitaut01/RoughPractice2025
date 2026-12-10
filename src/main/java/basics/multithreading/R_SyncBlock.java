package basics.multithreading;

class Counter3 {
    int count = 0;

    void increment() {
        synchronized (this) {  // 👈 Locking on the current instance
            count++;
        }
    }
}

/**
 * Same fix as {@link R_4RaceSolvedSyn}, but synchronizing only a critical section
 * ({@code synchronized (this)}) instead of the whole method. This keeps the lock on the
 * shared {@link Counter3} instance while allowing non-critical code (if any) to run
 * outside the lock.
 */
public class R_SyncBlock {
    public static void main(String[] args) throws InterruptedException {
        Counter3 counter = new Counter3();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) counter.increment();
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) counter.increment();
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final Count: " + counter.count); // ✅ Always 2000
    }

    //Why Use a Block Instead of Method?
    //Method	Behavior
    //synchronized void increment()	Locks entire method
    //synchronized (this) block	Locks only critical section (can improve performance)
    //
    //Use block-level sync when:
    //
    //Only a part of the method accesses shared data
    //
    //Other parts of the method don’t need locking
}
