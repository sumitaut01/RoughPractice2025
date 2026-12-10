package basics.style_object_creation;

/**
 * Object-creation style: an anonymous subclass of {@link One} with an instance initializer
 * block ({@code { name = ...; age = ...; }}) sets the fields without a constructor. The
 * result of {@code toString()} is computed but discarded, so nothing is printed.
 */
public class Driver {

    public static void main(String[] args) {

        new One() {
            {
                name = "sumit";
                age = 12;
            }
        }.toString();
    }

}
