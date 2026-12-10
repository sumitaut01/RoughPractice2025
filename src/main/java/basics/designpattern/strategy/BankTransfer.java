package basics.designpattern.strategy;

/** Strategy implementation: pays by bank transfer. */
public class BankTransfer implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Paying "+amount +" with Bank Transfer");
    }
}
