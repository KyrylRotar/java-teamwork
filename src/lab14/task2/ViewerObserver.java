package lab14.task2;

import lab14.EventLogger;

public class ViewerObserver implements SessionObserver {
    private final String viewerName;
    private boolean hasTicket;
    private final boolean waitingForPremiere;

    public ViewerObserver(String viewerName, boolean hasTicket, boolean waitingForPremiere) {
        this.viewerName = viewerName;
        this.hasTicket = hasTicket;
        this.waitingForPremiere = waitingForPremiere;
    }

    public void buyTicket() {
        this.hasTicket = true;
    }

    @Override
    public String getObserverName() {
        return "Глядач " + viewerName;
    }

    @Override
    public void update(String movieTitle, String sessionTime, SessionEventType eventType, String details) {
        if (eventType == SessionEventType.PREMIERE_SALES_OPENED) {
            if (waitingForPremiere) {
                EventLogger.log("ViewerObserver",
                        "Глядач [" + viewerName + "] отримав сповіщення про старт продажу на прем'єру «" + movieTitle + "» та переходить до бронювання");
            } else {
                EventLogger.log("ViewerObserver",
                        "Глядач [" + viewerName + "] проігнорував старт продажу (не підписаний на анонс прем'єри)");
            }
            return;
        }

        if (hasTicket) {
            EventLogger.log("ViewerObserver",
                    "Глядач [" + viewerName + "] (власник квитка) отримав важливе повідомлення про «" + movieTitle + "»: " + details);
        } else {
            EventLogger.log("ViewerObserver",
                    "Глядач [" + viewerName + "] отримав загальне оновлення афіші щодо «" + movieTitle + "»: " + details);
        }
    }
}