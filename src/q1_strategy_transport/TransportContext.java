package q1_strategy_transport;

/**
 * Contexto que utiliza o Strategy (Transport) para cálculo.
 */
public class TransportContext {
    private Transport strategy;

    public void setStrategy(Transport strategy) {
        this.strategy = strategy;
    }

    public double executeCalculation(double value) {
        if (strategy == null) {
            throw new IllegalStateException("Nenhuma estratégia de transporte definida!");
        }
        return strategy.calculateFare(value);
    }
}
