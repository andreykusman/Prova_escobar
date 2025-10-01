package q2_factory_payment;

/**
 * Implementação de pagamento via PIX.
 */
public class PixProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Pagamento de R$ " + amount + " realizado via PIX.");
    }
}
