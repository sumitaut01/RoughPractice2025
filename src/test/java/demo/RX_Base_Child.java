package demo;

import org.testng.annotations.Test;

/**
 * Child of {@link Rx_Base} with a single grouped test: inherits every lifecycle
 * callback from the parent so the console shows the full TestNG ordering, then prints
 * "Inside Test".
 */
public class RX_Base_Child extends Rx_Base{

    @Test(groups = "Test")
    public void Demo(){
        System.out.println("Inside Test");
    }
}
