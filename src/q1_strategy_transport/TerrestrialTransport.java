package q1_strategy_transport;

/**
 * Transporte terrestre calcula tarifa baseada na distância.
 */
public class TerrestrialTransport implements Transport {
    @Override
    public double calculateFare(double distanceKm) {
        return distanceKm * 2.5; // tarifa fictícia: R$2,50 por km
    }
}
