package lab15.task3;

import lab15.EventLogger;

public abstract class SessionClosingProcess {
    protected final String hallName;
    protected final String movieTitle;

    public SessionClosingProcess(String hallName, String movieTitle) {
        this.hallName = hallName;
        this.movieTitle = movieTitle;
    }

    // Шаблонний метод (final забороняє підкласам змінювати порядок етапів)
    public final void closeSession() {
        EventLogger.log(getSessionType(),
                "Початок процедури закриття сеансу «" + movieTitle + "» (Зал: " + hallName + ")");

        turnOnLights();
        letViewersOut();
        inspectHall();
        performSpecialService(); // Необов'язковий етап (hook), який перевизначається за потреби
        cleanHall();
        prepareForNextSession();
        generateReport();

        EventLogger.log(getSessionType(),
                "Процедуру закриття сеансу «" + movieTitle + "» повністю завершено");
    }

    protected abstract String getSessionType();

    private void turnOnLights() {
        EventLogger.log(getSessionType(), "Етап 1: Увімкнення основного освітлення в залі " + hallName);
    }

    private void letViewersOut() {
        EventLogger.log(getSessionType(), "Етап 2: Відкриття виходів та випуск глядачів із залу");
    }

    private void inspectHall() {
        EventLogger.log(getSessionType(), "Етап 3: Перевірка залу на забуті речі та справність крісел");
    }

    // Hook-метод із поведінкою за замовчуванням (для звичайного 2D додаткових дій немає)
    protected void performSpecialService() {
        EventLogger.log(getSessionType(), "Додатковий етап: Спеціальне обслуговування не потрібне (стандартний регламент)");
    }

    private void cleanHall() {
        EventLogger.log(getSessionType(), "Етап 4: Планове прибирання рядів та проходів у залі " + hallName);
    }

    private void prepareForNextSession() {
        EventLogger.log(getSessionType(), "Етап 5: Провітрювання та підготовка обладнання до наступного сеансу");
    }

    // Спільний незмінний етап формування звіту для всіх видів сеансів
    private void generateReport() {
        EventLogger.log(getSessionType(),
                "Етап 6: Формування уніфікованого звіту про закриття сеансу «" + movieTitle + "» (Зал: " + hallName + ")");
    }
}