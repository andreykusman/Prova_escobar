package q5_prototype_templates;

import java.util.HashMap;
import java.util.Map;

/**
 * Gerenciador de templates que armazena protótipos e fornece clones.
 */
public class TemplateManager {
    private Map<String, DocumentTemplate> templates = new HashMap<>();

    public void addTemplate(String key, DocumentTemplate template) {
        templates.put(key, template);
    }

    public DocumentTemplate getTemplate(String key) {
        DocumentTemplate template = templates.get(key);
        if (template != null) {
            return template.clone();
        }
        throw new IllegalArgumentException("Template não encontrado: " + key);
    }
}
