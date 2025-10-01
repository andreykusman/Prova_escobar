package q3_observer_news;

/**
 * Classe que representa um leitor/assinante (Observer).
 */
public class News implements Subscriber {
    private String name;

    public News(String name) {
        this.name = name;
    }

    @Override
    public void update(String topic, String news) {
        System.out.println("[" + name + "] recebeu notícia em " + topic + ": " + news);
    }

    @Override
    public String toString() {
        return "Leitor " + name;
    }
}
