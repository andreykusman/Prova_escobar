package q4_decorator_report;

/**
 * Demonstração da Questão 4 - Decorator Pattern
 * 
 * Justificativa do uso:
 * O Decorator Pattern foi utilizado para permitir adicionar funcionalidades extras
 * aos relatórios (estatísticas, gráficos, exportação PDF) de forma flexível
 * e sem alterar o código do relatório básico (BasicReport).
 * Cada decorador é independente e pode ser combinado, garantindo extensibilidade
 * e manutenção simplificada.
 */
public class Q4Main {
    public static void main(String[] args) {
        Report report = new BasicReport();
        System.out.println("\n--- Relatório Básico ---");
        report.generate();

        Report reportWithStats = new BillingStatsDecorator(new BasicReport());
        System.out.println("\n--- Relatório com Estatísticas ---");
        reportWithStats.generate();

        Report reportWithStatsAndGraphs = new GraphDecorator(reportWithStats);
        System.out.println("\n--- Relatório com Estatísticas e Gráficos ---");
        reportWithStatsAndGraphs.generate();

        Report fullReport = new PdfExportDecorator(reportWithStatsAndGraphs);
        System.out.println("\n--- Relatório Completo (Básico + Estatísticas + Gráficos + PDF) ---");
        fullReport.generate();
    }
}
