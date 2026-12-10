package basics.singleton;

/**
 * Eager (early) singleton: the single instance is created when the class is first loaded,
 * via a {@code private static final} field plus a private constructor and a static
 * {@code getInstance()} accessor. Thread-safe by construction; the trade-off is that the
 * instance is allocated even if never used.
 */
public class SingletonEarlyInstantiation {

    // Instance is created when the class is initialized
    private static final SingletonEarlyInstantiation instance =
            new SingletonEarlyInstantiation();

    // Private constructor
    private SingletonEarlyInstantiation() {
    }

    // Global access point
    public static SingletonEarlyInstantiation getInstance() {
        return instance;
    }
}

/*
Lazy  → create object inside getInstance()
        Early → create object while declaring instance
 */
