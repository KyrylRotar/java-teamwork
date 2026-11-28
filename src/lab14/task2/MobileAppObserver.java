package lab14.task2;

import lab14.EventLogger;

public class MobileAppObserver implements SessionObserver {
    @Override
    public String getObserverName() {
        return "Мобільний застосунок";
    }

    @Override
    public void update(String movieTitle, String sessionTime, SessionEventType eventType, String details) {
        EventLogger.log("MobileAppObserver",
                "Розіслано Push-сповіщення в застосунку щодо «" + movieTitle + "» [" + eventType.getDescription() + "]: " + details);
    }
}