package patterns.fluent;

/**
 * Demonstrates the fluent chain: chaining enterUsername -> enterPassword -> clickLogin
 * produces a HomePage, so a whole login reads as one expression.
 */
public class Test {

    // The fluent chain: each method returns an object the next call can act on
    HomePage homePage =
            new LoginPage()
                    .enterUsername("admin")
                    .enterPassword("admin123")
                    .clickLogin();
}
