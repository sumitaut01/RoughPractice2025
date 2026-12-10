package selenium.waits;

import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.function.Function;

/**
 * FluentWait examples that wait on a plain value (not a browser).
 *
 * <p>FluentWait is generic: it repeatedly evaluates a condition on any object
 * you give it. The two demos intentionally end in a TimeoutException because
 * the condition never becomes true.
 */
public class R1_FlunentWait {
    public static void main(String[] args) throws InterruptedException {

        String s="s";
        // The wait stores the ORIGINAL "s" reference; later s = s + i does not
        // change what the wait evaluates, so length() never exceeds 1.
        FluentWait<String> fluentWait=new FluentWait<String>(s);
        fluentWait.ignoring(Exception.class)
                .pollingEvery(Duration.ofSeconds(1))
                .withTimeout(Duration.ofSeconds(10))
                .withMessage("waiting---");

        for(int i=0;i<5;i++){
            s=s+i; // new String object, but fluentWait still holds "s"
            fluentWait.until(st->st.length()>5);
            Thread.sleep(1);
        }
        //Exception in thread "main" org.openqa.selenium.TimeoutException: Expected condition failed: waiting--- (tried for 10 second(s) with 1000 milliseconds interval)
        //Build info: version: '4.34.0', revision: '707dcb4246*'
        //System info: os.name: 'Windows 11', os.arch: 'amd64', os.version: '10.0', java.version: '21.0.2'
        //Driver info: driver.version: unknown
        //	at org.openqa.selenium.support.ui.FluentWait.timeoutException(FluentWait.java:265)
        //	at org.openqa.selenium.support.ui.FluentWait.until(FluentWait.java:228)
        //	at selenium.waits.R1_FlunentWait.main(R1_FlunentWait.java:21)

    }

    /**
     * Same FluentWait idea with an Integer condition.
     * NOTE: the wait holds the original Integer 0; bf.apply(j) only computes a
     * boolean and never feeds j to the wait, so until() times out.
     */
    @Test
    public void Rough() throws InterruptedException {
    Integer i=0;
        FluentWait<Integer> fw= new FluentWait<>(i)
                .ignoring(Exception.class)
                .pollingEvery(Duration.ofMillis(500))
                .withMessage("Still not 5")
                .withTimeout(Duration.ofSeconds(3));

        Function<Integer,Boolean> bf=  a->a==5;
        for(int j=0;j<6;j++) {
            Thread.sleep(1000);
            bf.apply(j);
        }

        fw.until(bf);// actual call
    }
}

//Generic Interface
//public interface Wait<F> {
//    <T> T until(Function<? super F, T> isTrue);
//}
