package q5_prototype_templates;

/**
 * Demonstração da Questão 5 - Prototype Pattern
 * 
 * Justificativa do uso:
 * O Prototype Pattern foi utilizado para criar rapidamente cópias de modelos de documentos
 * (currículos, propostas) e personalizá-los para clientes específicos. Isso evita
 * recriar toda a estrutura do documento do zero, garantindo eficiência e flexibilidade
 * na personalização de templates.
 */
public class Q5Main {
    public static void main(String[] args) {
        TemplateManager manager = new TemplateManager();

        manager.addTemplate("curriculo", new ResumeTemplate("Branco", "Arial", "LogoEmpresa"));
        manager.addTemplate("proposta", new ProposalTemplate("Cinza", "Times New Roman", "LogoEmpresa"));

        DocumentTemplate cvJoao = manager.getTemplate("curriculo");
        cvJoao.customize("Azul", "Verdana", "LogoJoao");
        cvJoao.show();

        DocumentTemplate propostaMaria = manager.getTemplate("proposta");
        propostaMaria.customize("Verde", "Calibri", "LogoMaria");
        propostaMaria.show();

        DocumentTemplate cvBase = manager.getTemplate("curriculo");
        cvBase.show();
    }
}
