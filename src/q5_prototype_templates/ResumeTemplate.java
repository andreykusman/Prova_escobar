package q5_prototype_templates;

/**
 * Modelo de currículo (Resume).
 */
public class ResumeTemplate implements DocumentTemplate {
    private String color;
    private String font;
    private String logo;

    public ResumeTemplate(String color, String font, String logo) {
        this.color = color;
        this.font = font;
        this.logo = logo;
    }

    @Override
    public DocumentTemplate clone() {
        return new ResumeTemplate(this.color, this.font, this.logo);
    }

    @Override
    public void customize(String color, String font, String logo) {
        this.color = color;
        this.font = font;
        this.logo = logo;
    }

    @Override
    public void show() {
        System.out.println("📄 Currículo | Cor: " + color + ", Fonte: " + font + ", Logo: " + logo);
    }
}
