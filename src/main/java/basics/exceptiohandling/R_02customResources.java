package basics.exceptiohandling;

/**
 * try-with-resources with a custom {@link AutoCloseable}: {@code close()} is called
 * automatically when the try block ends (even on exception), so the output is
 * "Using resource" then "Closed resource".
 */
public class R_02customResources {
    public static void main(String[] args) {
        try (MyResource r = new MyResource()) {
            r.use();
        }

//        Using resource
//        Closed resource
    }
}

//AutoCloseable responsible
class MyResource implements AutoCloseable {
    public void use() {
        System.out.println("Using resource");
    }
    //below method
    public void close() {
        System.out.println("Closed resource");
    }
}
