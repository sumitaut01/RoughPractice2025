package basics.maven;

/**
 * Reading Maven profile properties: values like {@code env}, {@code baseUrl}, {@code dbUrl}
 * are injected as system properties by a Maven profile (see the pom's {@code -Puat} run),
 * so they are null when you run this class directly from the IDE. Run via
 * {@code mvn clean test -Puat} (or with {@code -Denv=uat ...}) to see them populated.
 */
public class R_01ProfilesVariablesFromPOm {

    public static void main(String[] args) {

        // if we run dreictly from here all will be null like below
        //Env: null
        //Base URL: null
        System.out.println("Env: " + System.getProperty("env"));
        System.out.println("Base URL: " + System.getProperty("baseUrl"));
        System.out.println("DB URL: " + System.getProperty("dbUrl"));

// this        mvn clean test -Puat

    }
}
