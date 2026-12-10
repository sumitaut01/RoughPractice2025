package demo.threadlocal;

import org.testng.annotations.Test;

/**
 * ThreadLocal demo: writes "Neha0".."Neha4" to the same {@link Parent} holder.
 * Compare with {@link Class1}: when both run in parallel, neither sees the other's values.
 */
public class Class2 {
    @Test
    public void run(){
        for (int i=0;i<5;i++){
            // Same holder, but this value belongs only to this thread.
            Parent.setCommon("Neha"+i);
            System.out.println(Parent.getCommon());
        }
    }

}
