package basics.designpattern.strategy;

/**
 * Strategy demo: swap the PaymentStrategy at runtime and call pay() on each.
 */
public class PaymentTest {

    public static void main(String[] args) {

    PaymentContext paymentContext=new PaymentContext();
    // Pick a strategy and store it in the context.
       PaymentStrategy paymentStrategy= new BankTransfer();
    paymentContext.setPaymentStrategy(paymentStrategy);
        paymentStrategy.pay(12);//Paying 12.0 with Bank Transfer

         // Swap to a different implementation - same call, different behaviour.
         paymentStrategy= new CreditCardPayment();
         paymentStrategy.pay(12);//Paying 12.0 with CreditCard
    }
}
