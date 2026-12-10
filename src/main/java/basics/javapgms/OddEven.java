package basics.javapgms;

/**
 * Print odd/even numbers 1..10 using two cooperating threads.
 *
 * <p>{@code wait()} releases the lock while a thread waits; {@code notify()}
 * wakes the other one. Both threads loop under the same monitor so only one can
 * print at a time.
 *
 * <p>NOTE: if one thread finishes first, the other can wait forever (the classic
 * missed-notify hang). A {@code join()} with a timeout, or a stop flag, would
 * make this safer.
 */
public class OddEven {
    static int num = 1;
    static Object lock = new Object();

    public static void main(String[] args) {
        Thread odd = new Thread(() -> {
            while (num <= 10) {
                synchronized (lock) {
                    if (num % 2 != 0) {
                        System.out.println("Odd: " + num++);
                        lock.notify();
                    } else {
                        try { lock.wait(); } catch (Exception e) {}
                    }
                }
            }
        });

        Thread even = new Thread(() -> {
            while (num <= 10) {
                synchronized (lock) {
                    if (num % 2 == 0) {
                        System.out.println("Even: " + num++);
                        lock.notify();
                    } else {
                        try { lock.wait(); } catch (Exception e) {}
                    }
                }
            }
        });

        odd.start();
        even.start();
    }
}
