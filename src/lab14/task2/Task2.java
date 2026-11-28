package lab14.task2;

import lab14.EventLogger;

public class Task2 {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        EventLogger.log("Task2", "=== ДЕМОНСТРАЦІЯ ЗАВДАННЯ 2: СПОВІЩЕННЯ ПРО ЗМІНИ В АФІШІ (OBSERVER) ===");

        MovieScheduleSession premiereSession = new MovieScheduleSession("Дюна: Месія", "19:30");

        WebsiteObserver website = new WebsiteObserver();
        MobileAppObserver mobileApp = new MobileAppObserver();
        ViewerObserver viewerOlena = new ViewerObserver("Олена", false, true);
        ViewerObserver viewerAndriy = new ViewerObserver("Андрій", false, true);

        // 1. Глядачі підписуються на прем'єру, відкривається продаж
        EventLogger.log("Task2", "--- Крок 1: Підписка на прем'єру та відкриття продажу квитків ---");
        premiereSession.subscribe(website);
        premiereSession.subscribe(mobileApp);
        premiereSession.subscribe(viewerOlena);
        premiereSession.subscribe(viewerAndriy);

        premiereSession.openPremiereSales();
        System.out.println();

        // Олена та Андрій купують квитки після відкриття продажу
        viewerOlena.buyTicket();
        viewerAndriy.buyTicket();

        // 2. Перенести сеанс — сповіщення отримують глядачі з квитками (та канали афіші)
        EventLogger.log("Task2", "--- Крок 2: Перенесення часу сеансу ---");
        premiereSession.reschedule("20:15");
        System.out.println();

        // 3. Один глядач відписується, сеанс скасовується — він сповіщення не отримує
        EventLogger.log("Task2", "--- Крок 3: Відписка одного глядача та скасування сеансу ---");
        premiereSession.unsubscribe(viewerAndriy);
        premiereSession.cancel("Технічні роботи у залі IMAX");

        EventLogger.log("Task2", "=== ДЕМОНСТРАЦІЮ ЗАВДАННЯ 2 ЗАВЕРШЕНО ===");
    }
}