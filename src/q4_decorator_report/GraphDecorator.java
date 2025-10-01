package q4_decorator_report;

/**
 * Decorador que adiciona gráficos ao relatório.
 */
public class GraphDecorator extends ReportDecorator {

    public GraphDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public void generate() {
        super.generate();
        System.out.println("📊 Gráficos adicionados ao relatório.");
    }
}
