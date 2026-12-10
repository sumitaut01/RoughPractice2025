package basics.designpattern.strategy;

/**
 * Strategy interface: every payment method implements {@link #pay(double)}.
 * The caller can swap implementations without changing its own code.
 */
public interface PaymentStrategy {

    void pay(double amount);

}
