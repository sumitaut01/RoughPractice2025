package basics.enums;

/**
 * Parse a String into an enum with {@code valueOf(...toUpperCase())} and branch on it in
 * a switch. "pass" -&gt; PASS prints "passed".
 *
 * <p>NOTE: {@code valueOf} is case-sensitive and throws IllegalArgumentException for an
 * unknown name, which is why the value is upper-cased first.
 */
public class Rough {

    public static void main(String[] args) {

        String curr = "pass";

        // valueOf matches the enum constant name exactly, so uppercase first.
        TEST currEnum = TEST.valueOf(curr.trim().toUpperCase());

        // Branch on the enum constant using an enhanced switch.
        switch (currEnum) {
            case PASS -> System.out.println("passed");
            case FAIL -> System.out.println("fail");
            default -> System.out.println("general");
        }

    }
}

// The enum constants used by the switch in main above.
enum TEST {
    PASS,
    FAIL,
    SKIP
}
