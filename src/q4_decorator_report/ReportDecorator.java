package q4_decorator_report;

/**
 * Classe abstrata para os decoradores de relatório.
 */
public abstract class ReportDecorator implements Report {
    protected Report decoratedReport;

    public ReportDecorator(Report decoratedReport) {
        this.decoratedReport = decoratedReport;
    }

    @Override
    public void generate() {
        decoratedReport.generate();
    }
}
