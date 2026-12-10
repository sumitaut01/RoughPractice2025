package basics.javapgms.citi_preparation.pgms.whatsapp;

/**
 * Double-checked locking lazy singleton. {@code volatile} is required for safe
 * publication across threads.
 *
 * <p>BUG: the inner branch returns {@code new SingletonLazy()} instead of assigning
 * it to {@code instance}, so every call creates a fresh object (no longer a
 * singleton). It should be {@code instance = new SingletonLazy();} then
 * {@code return instance;}.
 */
public class SingletonLazy {
    private volatile static SingletonLazy instance;
    private SingletonLazy(){
    }
    public static SingletonLazy getSingletonLazyInstance() {
        if (instance == null) {
            synchronized (SingletonLazy.class) {
                if (instance == null) {
                    // BUG: should assign to instance, not just return a new one.
                    return new SingletonLazy();
                }
            }

        }
        return instance;
    }
}
