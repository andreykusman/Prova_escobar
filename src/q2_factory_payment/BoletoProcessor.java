package q2_factory_payment;

/**
 * Implementação de pagamento via boleto bancário.
 */
public class BoletoProcessor implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Pagamento de R$ " + amount + " gerado via Boleto Bancário.");
    }
}
