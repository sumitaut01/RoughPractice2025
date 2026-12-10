package basics.enums;

import java.util.EnumSet;

/**
 * {@link java.util.EnumSet} holds enum constants compactly (as a bit vector). Here
 * {@code EnumSet.of(READ, WRITE)} builds a set containing exactly those two
 * permissions; it is faster and smaller than a generic Set of enums.
 */
public class EnumSetWork {

    public static void main(String[] args) {

        enum Permission {
            READ,
            WRITE,
            DELETE
        }

        EnumSet<Permission> perms =
                EnumSet.of(Permission.READ, Permission.WRITE);

        System.out.println(perms);
    }
}
