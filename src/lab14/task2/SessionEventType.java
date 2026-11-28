package lab14.task2;

public enum SessionEventType {
    PREMIERE_SALES_OPENED("Відкриття продажу на прем'єру"),
    SESSION_RESCHEDULED("Перенесення сеансу"),
    SESSION_CANCELLED("Скасування сеансу");

    private final String description;

    SessionEventType(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}