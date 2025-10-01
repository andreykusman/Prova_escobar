package q2_factory_payment;

/**
 * Demonstração da Questão 2 - Factory Method
 * 
 * Justificativa do uso:
 * A Factory foi utilizada para instanciar dinamicamente o processador de pagamento correto
 * (Cartão de Crédito, Boleto ou PIX) sem que o código principal precise conhecer
 * os detalhes da criação de cada objeto. Isso permite fácil manutenção e expansão futura,
 * adicionando novos meios de pagamento sem modificar o Q2Main.
 */
public class Q2Main {
    public static void main(String[] args) {
        PaymentProcessor processor1 = PaymentProcessorFactory.createProcessor("credito");
        processor1.processPayment(120.50);

        PaymentProcessor processor2 = PaymentProcessorFactory.createProcessor("boleto");
        processor2.processPayment(300.00);

        PaymentProcessor processor3 = PaymentProcessorFactory.createProcessor("pix");
        processor3.processPayment(75.99);
    }
}
