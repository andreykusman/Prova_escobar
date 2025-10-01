package q4_decorator_report;

/**
 * Decorador que adiciona exportação em PDF ao relatório.
 */
public class PdfExportDecorator extends ReportDecorator {

    public PdfExportDecorator(Report decoratedReport) {
        super(decoratedReport);
    }

    @Override
    public void generate() {
        super.generate();
        System.out.println("📄 Exportação em PDF habilitada.");
    }
}
