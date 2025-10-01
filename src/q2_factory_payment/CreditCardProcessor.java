package q2_factory_payment;

/**
 * Implementação de pagamento via cartão de crédito.
 */
public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Pagamento de R$ " + amount + " processado via Cartão de Crédito.");
    }
}
