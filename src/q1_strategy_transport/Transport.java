package q1_strategy_transport;

/**
 * Interface que define o contrato para cálculo de tarifa.
 * Cada modalidade de transporte implementa sua regra.
 */
public interface Transport {
    double calculateFare(double value);
}
