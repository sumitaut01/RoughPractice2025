package demo.threadlocal;

/**
 * ThreadLocal demo shared by {@link Class1} and {@link Class2}.
 *
 * <p>{@code common} is static, but its value is per thread. If TestNG runs the
 * two classes on different threads, each thread sees only the value it set.
 * On the same thread, each set overwrites the previous value.
 */
public class Parent {

    // One String per thread; the reference is shared, the values are not.
    private static final ThreadLocal<String> common = new ThreadLocal<>();

    public static String getCommon() {
        return common.get();
    }

    public static void setCommon(String value) {
        common.set(value);
    }

    public static void removeCommon() {
        common.remove(); // good practice to avoid memory leaks
    }
}
