package patterns.fluent;

/**
 * Fluent page-object example: each method performs a step and returns an object so calls
 * chain together. {@code enterUsername}/{@code enterPassword} return the same LoginPage;
 * {@code clickLogin} hands control to a HomePage.
 */
public class LoginPage {

    public LoginPage enterUsername(String username) {
        System.out.println("Entering username: " + username);
        return this; // return the same instance so the next call can be chained
    }

    public LoginPage enterPassword(String password) {
        System.out.println("Entering password: " + password);
        return this;
    }

    public HomePage clickLogin() {
        System.out.println("Clicking Login");
        return new HomePage(); // move to the next page after a successful login
    }
}