package Roughtestng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/**
 * TestNG basics: data providers, priority, invocationCount and enabled.
 *
 * <p>{@code @DataProvider} supplies the arguments for a test; the method runs
 * once per row. {@code priority} controls order (lower runs first).
 */
public class R1_DataDriving {
    /** Runs once per row returned by {@link #data()}. */
    @Test(dataProvider = "data")
    public void DataDriving(String first,String second){
        System.out.println(first+" "+second);
    }

    /** priority = -1 runs this before tests with the default priority (0). */
    @Test(priority =-1)
    public void Priority(){
        System.out.println("running method");
    }


    /** enabled = false means this method is skipped; invocationCount would run it twice. */
    @Test(invocationCount = 2,enabled = false)
    public void DataDriving(){
        System.out.println("running method");
    }

    //Returning 2 d array
    // Each inner array is one set of arguments: {"username","password"}.
    @DataProvider(name="data")
    public Object[][] data(){
        return new Object[][]
                {
                        {"username","password"},
                        {"sumit","password"},
                        {"neha","password"}
                };
    }
}
