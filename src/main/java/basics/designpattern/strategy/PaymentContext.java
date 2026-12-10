package basics.designpattern.strategy;

/**
 * Strategy-pattern context: holds the currently selected payment strategy.
 *
 * <p>NOTE: {@code PaymentTest} uses the strategy directly and only stores it
 * here, so this context does not actually delegate yet. A real context would
 * expose {@code pay(amount)} and call {@code paymentStrategy.pay(amount)}.
 */
public class PaymentContext {

    PaymentStrategy paymentStrategy;

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
}
