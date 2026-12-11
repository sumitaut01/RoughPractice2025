package basics.staticlearning;

/**
 * Static members: a static field ({@code R1_static}) belongs to the class and is shared, and
 * a static instance field plus {@code getInstance()} show the eager-singleton pattern. Static
 * members are initialized when the class loads; main can read them without an object.
 */
public class R1_Static {

    // A static field belongs to the class itself and is shared by all instances.
    static int R1_static = 5;

    // Eager singleton instance, created once when the class is loaded.
    static R1_Static instance = new R1_Static();
    public static void main(String[] args) {
        // Read the static field without needing to create an object first.
        System.out.println(R1_static);
    }

    public static R1_Static getInstance() {
        return instance;
    }
}
