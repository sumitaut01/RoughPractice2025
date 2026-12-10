package basics;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * {@link java.util.concurrent.atomic.AtomicInteger}: a thread-safe int with lock-free CAS
 * operations. Note that {@code getAndIncrement()} returns the value BEFORE incrementing, so
 * the first call prints 0 and the second (after {@code set(12)}) prints 12.
 */
public class R_XAtomicInteger {

    public static void main(String[] args) {

        AtomicInteger atomicInteger=new AtomicInteger(0);//0
        System.out.println(atomicInteger.get());//0
        System.out.println(atomicInteger.getAndIncrement());
        atomicInteger.set(12);
        System.out.println(atomicInteger.get());//12
        System.out.println(atomicInteger.getAndIncrement());//12
    }
}
