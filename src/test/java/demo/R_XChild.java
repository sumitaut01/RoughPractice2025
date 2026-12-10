package demo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * Child of {@link Rx_Base}: inherits the parent's configuration callbacks and adds
 * its own {@code @BeforeMethod} plus a grouped test.
 *
 * <p>Used to demonstrate TestNG ordering when a base class also has configuration
 * methods (parent @Before* run before child @Before*).
 */
public class R_XChild extends Rx_Base{

    @BeforeMethod
    public void beforeMethod(){
        System.out.println("BeforeMethod in R_XDemo");//Testing
    }
    @Test(groups = "grptest")
    public void demo(){
        System.out.println("Testing");//Testing
    }

//    @AfterSuite
//    public void AfterSuite(){
//        System.out.println("AfterSuite in R_XDemo");//Testing
//    }

}
