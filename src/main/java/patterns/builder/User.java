package patterns.builder;


import lombok.ToString;

/**
 * Immutable User built with the Builder pattern. The private constructor copies fields
 * from a Builder, and the static inner Builder gives fluent setters plus {@code build()}.
 * Lombok {@code @ToString} generates the toString() the demo prints.
 */
@ToString
public class User {



    private String name;
    private String city;
    private String email;

    // Private constructor: only the Builder can create a User
    private User(Builder builder) {
        this.name = builder.name;
        this.city = builder.city;
        this.email = builder.email;
    }

    public static class Builder {

        private String name;
        private String city;
        private String email;

        // Each setter stores the value and returns this so calls can be chained
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public Builder city(String city) {
            this.city = city;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        // Produce the finished immutable User from the accumulated fields
        public User build() {
            return new User(this);
        }
    }
}