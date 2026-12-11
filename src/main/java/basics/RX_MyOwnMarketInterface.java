package basics;

/**
 * A marker interface ({@code Auditable} with no methods) used to tag classes. The
 * {@code log} method checks {@code obj instanceof Auditable} to decide whether to audit an
 * object - the "marker" carries meaning without any methods. Run main to see Order audited
 * and Customer skipped.
 */
public class RX_MyOwnMarketInterface {
    public static void log(Object obj) {
        if (obj instanceof Auditable) { // instanceof checks the marker tag at runtime
            System.out.println("Audit log: " + obj.getClass().getSimpleName()); //Audit log: Order
        } else {
            System.out.println("Skipping audit for: " + obj.getClass().getSimpleName()); //Skipping audit for: Customer
        }
    }

    public static void main(String[] args) {
        log(new Order());
        log(new Customer());
    }

}

// Step 1: Define empty interface
interface Auditable { }

// Step 2: Implement it in some classes
class Order implements Auditable {
    int orderId;
    double amount;
}

class Customer { // Not auditable
    String name;
}

