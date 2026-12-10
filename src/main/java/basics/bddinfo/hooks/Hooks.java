package basics.bddinfo.hooks;

/*
Scenario Hooks execute before and after every scenario.
In the above example, executed two times for two scenarios.
Note we can have multiple before after and the can give then int value to decide which executes first or later
 */

import com.github.tomakehurst.wiremock.stubbing.Scenario;

/**
 * Cucumber-style hooks sketch: {@code @Before}/{@code @After} run around every scenario, and
 * an optional {@code order} value controls their sequence. The annotations are commented out
 * and the {@code Scenario} import is WireMock's (the wrong type) - this is illustrative only,
 * not a working Cucumber step definition.
 */
public class Hooks {

//	@Before
    public void beforeScenario(Scenario scenario){
        System.out.println("This will run before the Scenario");
    }

	//@After
    public void afterScenario(Scenario scenario){
        // this is guarantted to run as per docs... u can
        System.out.println("This will run after the Scenario");
    }
}
