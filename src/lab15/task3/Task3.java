package lab15.task3;

import lab15.EventLogger;

public class Task3 {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        EventLogger.log("Task3", "=== ДЕМОНСТРАЦІЯ ЗАВДАННЯ 3: ЗАКРИТТЯ СЕАНСУ (TEMPLATE METHOD) ===");

        // 1. Закрити 2D-сеанс
        EventLogger.log("Task3", "--- Крок 1: Закриття стандартного 2D-сеансу ---");
        SessionClosingProcess twoDSession = new TwoDSessionClosing("Зелений", "Інтерстеллар");
        twoDSession.closeSession();
        System.out.println();

        // 2. Закрити 3D-сеанс тією самою процедурою (збір окулярів)
        EventLogger.log("Task3", "--- Крок 2: Закриття 3D-сеансу ---");
        SessionClosingProcess threeDSession = new ThreeDSessionClosing("Червоний 3D", "Аватар: Шлях води", 120);
        threeDSession.closeSession();
        System.out.println();

        // 3. Закрити VIP-сеанс тією самою процедурою (заміна пледів і збір посуду)
        EventLogger.log("Task3", "--- Крок 3: Закриття VIP-сеансу ---");
        SessionClosingProcess vipSession = new VipSessionClosing("VIP Lounge", "Дюна: Месія");
        vipSession.closeSession();

        EventLogger.log("Task3", "=== ДЕМОНСТРАЦІЮ ЗАВДАННЯ 3 ЗАВЕРШЕНО ===");
    }
}