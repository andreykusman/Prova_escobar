package q1_strategy_transport;

/**
 * Demonstração da Questão 1 - Strategy Pattern
 * 
 * Justificativa do uso:
 * O Strategy Pattern foi utilizado porque cada tipo de transporte
 * possui uma regra própria para cálculo da tarifa (terrestre, aéreo, marítimo).
 * Com o padrão Strategy, o código principal (Q1Main) pode trabalhar
 * de forma genérica, sem precisar conhecer os detalhes de cada algoritmo.
 * Isso torna o sistema flexível, extensível e mantém o código limpo.
 */
public class Q1Main {
    public static void main(String[] args) {
        TransportContext context = new TransportContext();

        context.setStrategy(new TerrestrialTransport());
        System.out.println("Tarifa terrestre (100km): R$ " + context.executeCalculation(100));

        context.setStrategy(new AirTransport());
        System.out.println("Tarifa aérea (50kg): R$ " + context.executeCalculation(50));

        context.setStrategy(new MaritimeTransport());
        System.out.println("Tarifa marítima (30m³): R$ " + context.executeCalculation(30));
    }
}
