package basics.exceptiohandling;

//Step 1: Extend from Exception(Checked)
// or RuntimeException(unchecked)

/**
 * Custom UNCHECKED exception scenario: {@link InvalidAgeException} extends
 * {@link RuntimeException}, so {@code registerUser} needs no {@code throws} clause and
 * the caller may catch it or not. Age 15 triggers the exception; the catch prints its
 * message.
 */
public class R_01ExceptionCustom {

    public static void main(String[] args)  {

            try {
                registerUser(15);
            } catch (InvalidAgeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        //Error: User must be 18 or older.

        static void registerUser(int age)  {
            if (age < 18) {
                throw new InvalidAgeException("User must be 18 or older.");
            }
            System.out.println("User registered successfully.");
        }

    }

    // or extends Exception
class InvalidAgeException extends RuntimeException {
    public InvalidAgeException(String message) {
        super(message);
    }
}
