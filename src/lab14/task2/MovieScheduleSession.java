package lab14.task2;

import java.util.ArrayList;
import java.util.List;
import lab14.EventLogger;

public class MovieScheduleSession {
    private final String movieTitle;
    private String sessionTime;
    private final List<SessionObserver> observers = new ArrayList<>();

    public MovieScheduleSession(String movieTitle, String sessionTime) {
        this.movieTitle = movieTitle;
        this.sessionTime = sessionTime;
    }

    public void subscribe(SessionObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
            EventLogger.log("MovieScheduleSession",
                    "Підписка оформлена: [" + observer.getObserverName() + "] стежить за сеансом «" + movieTitle + "»");
        }
    }

    public void unsubscribe(SessionObserver observer) {
        if (observers.remove(observer)) {
            EventLogger.log("MovieScheduleSession",
                    "Відписка виконана: [" + observer.getObserverName() + "] більше не отримує сповіщення про «" + movieTitle + "»");
        }
    }

    public void openPremiereSales() {
        EventLogger.log("MovieScheduleSession",
                "Ініційовано подію: відкрито продаж квитків на прем'єру «" + movieTitle + "» (" + sessionTime + ")");
        notifyObservers(SessionEventType.PREMIERE_SALES_OPENED, "Квитки вже доступні у касах та онлайн");
    }

    public void reschedule(String newTime) {
        String oldTime = this.sessionTime;
        this.sessionTime = newTime;
        EventLogger.log("MovieScheduleSession",
                "Ініційовано подію: сеанс «" + movieTitle + "» перенесено з " + oldTime + " на " + newTime);
        notifyObservers(SessionEventType.SESSION_RESCHEDULED, "Новий час початку: " + newTime + " (замість " + oldTime + ")");
    }

    public void cancel(String reason) {
        EventLogger.log("MovieScheduleSession",
                "Ініційовано подію: сеанс «" + movieTitle + "» (" + sessionTime + ") скасовано. Причина: " + reason);
        notifyObservers(SessionEventType.SESSION_CANCELLED, "Причина скасування: " + reason + ". Кошти за квитки буде повернено");
    }

    private void notifyObservers(SessionEventType eventType, String details) {
        // Копія списку захищає від помилок, якщо хтось відпишеться під час розсилки
        for (SessionObserver observer : new ArrayList<>(observers)) {
            observer.update(movieTitle, sessionTime, eventType, details);
        }
    }
}