package lab14.task2;

import lab14.EventLogger;

public class WebsiteObserver implements SessionObserver {
    @Override
    public String getObserverName() {
        return "Сайт кінотеатру «Кадр»";
    }

    @Override
    public void update(String movieTitle, String sessionTime, SessionEventType eventType, String details) {
        EventLogger.log("WebsiteObserver",
                "Оновлено афішу на вебсайті для фільму «" + movieTitle + "» [" + eventType.getDescription() + "]: " + details);
    }
}