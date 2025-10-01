package q2_factory_payment;

/**
 * Fábrica responsável por instanciar o processador correto.
 */
public class PaymentProcessorFactory {

    public static PaymentProcessor createProcessor(String type) {
        switch (type.toLowerCase()) {
            case "credito":
                return new CreditCardProcessor();
            case "boleto":
                return new BoletoProcessor();
            case "pix":
                return new PixProcessor();
            default:
                throw new IllegalArgumentException("Meio de pagamento inválido: " + type);
        }
    }
}
