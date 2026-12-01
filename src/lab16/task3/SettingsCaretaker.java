package lab16.task3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

import lab16.EventLogger;

public class SettingsCaretaker {
    private final Map<String, HallSettingsMemento> history = new LinkedHashMap<>();

    public void save(String name, HallSettings originator) {
        history.put(name, originator.save(name));
    }

    public void restore(String name, HallSettings originator) {
        HallSettingsMemento memento = history.get(name);
        if (memento == null) {
            throw new IllegalArgumentException("Немає збережених налаштувань «" + name + "»");
        }
        originator.restore(memento);
    }

    public Set<String> getNames() {
        return Collections.unmodifiableSet(history.keySet());
    }

    public void logNames() {
        EventLogger.log("SettingsCaretaker", "збережені налаштування: " + String.join(", ", history.keySet()));
    }
}
