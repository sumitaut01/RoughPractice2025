package demo.testngcontexts;

import org.testng.ITestContext;
import org.testng.annotations.Test;

//https://makeseleniumeasy.com/2020/01/06/testng-tutorials-68-sharing-data-between-tests-in-a-suite-using-isuite-itestcontext/
/**
 * Store data in {@link ITestContext} from one test method so another method in the
 * same <test> can read it. Here class 1 sets "username".
 *
 * <p>NOTE: ITestContext scope is the current &lt;test&gt; tag, so a value set in a
 * different test class may not be visible - use ISuite for suite-wide sharing (see
 * {@link R1_ISuiteContext2}).
 */
public class R1_ISuiteContext1 {

    @Test
    public void method1(ITestContext context){
        System.out.println("Method 1: Setting ITestContext in class 1 method 1");
        context.setAttribute("username", "myuser");

    }
}
