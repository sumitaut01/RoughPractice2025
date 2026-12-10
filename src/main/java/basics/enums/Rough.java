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

        String curr="pass";

        TEST currEnum=TEST.valueOf(curr.trim().toUpperCase());

        switch (currEnum){
            case PASS -> System.out.println("passed");
            case FAIL -> System.out.println("fail");
            default -> System.out.println("general");
        }

    }
}

enum TEST{
 PASS,
    FAIL,
    SKIP
}
