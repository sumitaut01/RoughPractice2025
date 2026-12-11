package basics;

import org.testng.annotations.Test;

/**
 * A static field shared across test methods: {@code Method1} and {@code Method2} both
 * mutate the single class-level {@code count}, so the value carries over between @Test
 * runs (11 then 12), unlike an instance field which would reset per object. Run as TestNG.
 */
public class R8_StaticBlock_2 {

    static int count = 10; // one shared copy for the class, not per-instance

    @Test
    public void Method1() {

        System.out.println("original count");
        System.out.println(count);

        count++;
        System.out.println("incremented count " + count);

    }

    @Test
    public void Method2() {
        count++;
        System.out.println("again incremented count " + count);

    }


    /*

    original count
10
incremented count 11
again incremented count 12
     */
}