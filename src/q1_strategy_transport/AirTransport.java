package q1_strategy_transport;

/**
 * Transporte aéreo calcula tarifa baseada no peso.
 */
public class AirTransport implements Transport {
    @Override
    public double calculateFare(double weightKg) {
        return weightKg * 10.0; // tarifa fictícia: R$10,00 por kg
    }
}
