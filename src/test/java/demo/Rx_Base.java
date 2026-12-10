package demo;

import org.testng.annotations.*;

/**
 * TestNG lifecycle callback base class: prints from every configuration annotation
 * (@BeforeSuite/@AfterSuite, @BeforeTest/@AfterTest, @BeforeGroups/@AfterGroups,
 * @BeforeClass/@AfterClass, @BeforeMethod) so subclasses reveal the execution order.
 *
 * <p>Ordering: Suite -> Test -> Class -> Method, and parent configs run before child
 * ones. NOTE: there is no @AfterMethod here, so the method-level teardown is not
 * demonstrated; subclasses add their own.
 */
public class Rx_Base {

    @BeforeSuite
    public void beforeSuite(){
        System.out.println("From Rx_Base  @BeforeSuite" );

    }

    @AfterSuite
    public void AfterSuite(){
        System.out.println("From Rx_Base  @AfterSuite" );
    }

    @BeforeGroups
    public void BeforeGroups(){
        System.out.println("From Rx_Base  @BeforeGroups" );
    }

    @AfterGroups
    public void AfterGroups(){
        System.out.println("From Rx_Base  @AfterGroups" );

    }

    @BeforeTest
    public void beforeTest(){
        System.out.println("From Rx_Base  @beforeTest" );
    }

    @AfterTest
    public void AfterTest(){
        System.out.println("From Rx_Base  @AfterTest" );
    }
    @BeforeClass
    public void beforeClass(){
        System.out.println("From Rx_Base  @beforeClass" );
    }

    @AfterClass
    public void AfterClass(){
        System.out.println("From Rx_Base  @AfterClass" );
    }

    @BeforeMethod
    public void BeforeMethod(){
        System.out.println("From Rx_Base  @BeforeMethod" );
    }

}
