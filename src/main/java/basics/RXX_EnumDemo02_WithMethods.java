package basics;

//Enum constants must come first
//        Fields cannot appear before constants
//        You can have fields/methods after the enum constants.



//Enum Features Summary
//        Feature	Example
//        Type-safe constants	Day.MONDAY, Status.NEW
//        Used in switch	Clean switch-case logic
//        Can have fields	code, description, etc.
//        Can have methods	getCode(), toString()
//        Can implement interfaces	✅ Yes
//        Can override methods	e.g., toString() per constant
/**
 * Enums with fields and methods: each {@code StatusCodes} constant carries a numeric
 * {@code code} set through a private constructor, exposed by {@code getCode()}. Constants
 * must be declared first, before any fields. Run main to print the constant and its code.
 */
public class RXX_EnumDemo02_WithMethods {

    public static void main(String[] args) {

        StatusCodes sc = StatusCodes.COMPLETED;
        System.out.println(sc); // uses the default toString -> "COMPLETED"
        System.out.println(sc.getCode()); // 2
//        COMPLETED
//        2
    }
}


enum StatusCodes {
    NEW(0), IN_PROGRESS(1), COMPLETED(2); // constants must come first
    private int code;

    StatusCodes(int code) { // implicitly private constructor
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
