package q2_factory_payment;

/**
 * Interface comum para todos os processadores de pagamento.
 */
public interface PaymentProcessor {
    void processPayment(double amount);
}
