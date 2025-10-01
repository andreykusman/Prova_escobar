package q5_prototype_templates;

/**
 * Modelo de proposta comercial (Proposal).
 */
public class ProposalTemplate implements DocumentTemplate {
    private String color;
    private String font;
    private String logo;

    public ProposalTemplate(String color, String font, String logo) {
        this.color = color;
        this.font = font;
        this.logo = logo;
    }

    @Override
    public DocumentTemplate clone() {
        return new ProposalTemplate(this.color, this.font, this.logo);
    }

    @Override
    public void customize(String color, String font, String logo) {
        this.color = color;
        this.font = font;
        this.logo = logo;
    }

    @Override
    public void show() {
        System.out.println("📑 Proposta Comercial | Cor: " + color + ", Fonte: " + font + ", Logo: " + logo);
    }
}
