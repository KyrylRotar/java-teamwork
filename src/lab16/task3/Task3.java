package lab16.task3;

import lab16.EventLogger;

public class Task3 {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        EventLogger.log("Task3", "=== ДЕМОНСТРАЦІЯ ЗАВДАННЯ 3: НАЛАШТУВАННЯ ЗАЛИ (MEMENTO) ===");

        HallSettings settings = new HallSettings(72, 55, 80, 68);
        SettingsCaretaker caretaker = new SettingsCaretaker();
        EventLogger.log("Task3", "початковий стан залу: " + settings.describe());

        EventLogger.log("Task3", "--- Крок 1: зберегти налаштування для бойовика ---");
        caretaker.save("бойовик", settings);

        EventLogger.log("Task3", "--- Крок 2: змінити налаштування для мультфільма ---");
        settings.setVolume(58);
        settings.setEqualizer(42);
        settings.setBrightness(92);
        settings.setContrast(76);
        EventLogger.log("Task3", "стан до збереження «мультфільм»: " + settings.describe());
        caretaker.save("мультфільм", settings);

        EventLogger.log("Task3", "--- Крок 3: невдалий експеримент ---");
        settings.setVolume(100);
        settings.setEqualizer(10);
        settings.setBrightness(25);
        settings.setContrast(15);
        EventLogger.log("Task3", "стан після невдалого експерименту: " + settings.describe());
        caretaker.logNames();

        EventLogger.log("Task3", "--- Крок 4: відновити «мультфільм» ---");
        caretaker.restore("мультфільм", settings);
        EventLogger.log("Task3", "стан після відновлення «мультфільм»: " + settings.describe());

        EventLogger.log("Task3", "--- Крок 5: відновити «бойовик» ---");
        caretaker.restore("бойовик", settings);
        EventLogger.log("Task3", "стан після відновлення «бойовик»: " + settings.describe());

        EventLogger.log("Task3", "=== ДЕМОНСТРАЦІЮ ЗАВДАННЯ 3 ЗАВЕРШЕНО ===");
    }
}
