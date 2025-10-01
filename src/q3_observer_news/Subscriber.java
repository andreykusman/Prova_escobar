package q3_observer_news;

/**
 * Interface que define um assinante (Observer).
 */
public interface Subscriber {
    void update(String topic, String news);
}
