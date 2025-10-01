package q3_observer_news;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe que representa um tópico de notícias (Subject).
 * Mantém a lista de inscritos e notifica quando há novas notícias.
 */
public class Topic {
    private String name;
    private List<Subscriber> subscribers = new ArrayList<>();

    public Topic(String name) {
        this.name = name;
    }

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println(subscriber + " se inscreveu no tópico: " + name);
    }

    public void unsubscribe(Subscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println(subscriber + " cancelou inscrição do tópico: " + name);
    }

    public void publishNews(String news) {
        System.out.println("\n[ " + name.toUpperCase() + " ] Nova notícia publicada: " + news);
        for (Subscriber s : subscribers) {
            s.update(name, news);
        }
    }

    @Override
    public String toString() {
        return "Tópico " + name;
    }
}
