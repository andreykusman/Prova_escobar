package q4_decorator_report;

/**
 * Decorador que adiciona estatísticas de faturamento ao relatório.
 */
public class BillingStatsDecorator extends ReportDecorator {

    public BillingStatsDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public void generate() {
        super.generate();
        System.out.println("➕ Estatísticas de faturamento adicionadas.");
    }
}
