package basics.collections.set;

import java.util.EnumSet;

/**
 * EnumSet example: a specialized Set for enum constants.
 *
 * <p>EnumSet is backed by a bit vector, so it is very fast and memory friendly.
 * {@code of(...)} creates a set containing exactly the listed constants.
 */
public class EnumSetDemo {

    public static void main(String[] args) {

        enum Permission {
            READ, WRITE, EXECUTE
        }
        EnumSet<Permission> userPerms = EnumSet.of(Permission.READ, Permission.WRITE);

        // contains() is an O(1) bit check.
        if (userPerms.contains(Permission.WRITE)) {
            System.out.println("User can write");
        }
    }

}
