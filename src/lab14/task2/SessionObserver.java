package lab14.task2;

public interface SessionObserver {
    String getObserverName();
    void update(String movieTitle, String sessionTime, SessionEventType eventType, String details);
}