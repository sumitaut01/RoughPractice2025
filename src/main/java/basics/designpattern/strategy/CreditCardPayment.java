package basics.designpattern.strategy;

/** Strategy implementation: pays by credit card. */
public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount +" with CreditCard ");
    }
}
