package q1_strategy_transport;

/**
 * Transporte marítimo calcula tarifa baseada no volume.
 */
public class MaritimeTransport implements Transport {
    @Override
    public double calculateFare(double volumeM3) {
        return volumeM3 * 5.0; // tarifa fictícia: R$5,00 por m³
    }
}
