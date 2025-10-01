package q4_decorator_report;

/**
 * Implementação básica do relatório.
 */
public class BasicReport implements Report {
    @Override
    public void generate() {
        System.out.println("Relatório básico: Lista de pedidos.");
    }
}
