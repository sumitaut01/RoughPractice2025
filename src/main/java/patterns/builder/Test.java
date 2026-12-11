package patterns.builder;

/**
 * Builds a User with the Builder pattern: set only the fields you need, in any order, then
 * call {@code build()}. Run main to print the resulting User.
 */
public class Test {

    public static void main(String[] args) {

        // Chain the setters and finish with build() to create the immutable User
        User user = new User.Builder()
                .name("Sumit")
                .city("Pune")
                .email("sumit@test.com")
                .build();


        System.out.println(user);//User(name=Sumit, city=Pune, email=sumit@test.com)

    }
}
