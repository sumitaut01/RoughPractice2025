package demo.threadlocal;

import org.testng.annotations.Test;

/**
 * ThreadLocal demo: writes "Sumit0".."Sumit4" to the shared {@link Parent}.
 * When run in parallel with {@link Class2}, the two sets of values stay isolated.
 */
public class Class1 {

    @Test
    public void run(){

        for (int i=0;i<5;i++){
            // Each set/get affects only the current thread.
            Parent.setCommon("Sumit"+i);

            System.out.println(Parent.getCommon());
        }
    }
}
