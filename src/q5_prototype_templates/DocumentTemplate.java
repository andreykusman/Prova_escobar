package q5_prototype_templates;

/**
 * Interface Prototype que define o contrato para clonagem de documentos.
 */
public interface DocumentTemplate extends Cloneable {
    DocumentTemplate clone();
    void customize(String color, String font, String logo);
    void show();
}
