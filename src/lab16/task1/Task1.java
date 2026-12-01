package lab16.task1;

import java.time.LocalDate;
import java.time.LocalTime;
import lab16.EventLogger;

public class Task1 {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        EventLogger.log("Task1", "=== ДЕМОНСТРАЦІЯ ЗАВДАННЯ 1: ОБХІД РОЗКЛАДУ СЕАНСІВ (ITERATOR) ===");

        CinemaSchedule schedule = new CinemaSchedule();
        LocalDate today = LocalDate.of(2026, 12, 1);
        LocalDate tomorrow = LocalDate.of(2026, 12, 2);

        // Наповнюємо розклад різними залами, включно з п'ятою залою
        schedule.addSession(new MovieSession("Червоний", today, LocalTime.of(18, 30), "Дюна: Месія", 14));
        schedule.addSession(new MovieSession("Зелений", today, LocalTime.of(14, 00), "Інтерстеллар", 0));
        schedule.addSession(new MovieSession("Зал №5 (IMAX)", today, LocalTime.of(16, 15), "Дюна: Месія", 42));
        schedule.addSession(new MovieSession("Синій", today, LocalTime.of(21, 00), "Аватар: Шлях води", 8));
        schedule.addSession(new MovieSession("Зал №5 (IMAX)", tomorrow, LocalTime.of(19, 00), "Дюна: Месія", 65));

        EventLogger.log("Task1", "Стан до обходу: у розкладі збережено 5 сеансів у 4 залах (включно з окремим розкладом Залу №5)");

        // 1. Сайт: усі сеанси на день у хронологічному порядку з усіх зал
        EventLogger.log("Task1", "--- Крок 1 (Сайт): Хронологічний обхід сеансів на " + today + " ---");
        SessionIterator dayIterator = schedule.createChronologicalDayIterator(today);
        while (dayIterator.hasNext()) {
            EventLogger.log("ChronologicalIterator", "Знайдено сеанс: " + dayIterator.next());
        }
        System.out.println();

        // 2. Мобільний застосунок: сеанси одного фільму
        EventLogger.log("Task1", "--- Крок 2 (Застосунок): Обхід сеансів фільму «Дюна: Месія» ---");
        SessionIterator movieIterator = schedule.createMovieFilterIterator("Дюна: Месія");
        while (movieIterator.hasNext()) {
            EventLogger.log("MovieFilterIterator", "Знайдено сеанс фільму: " + movieIterator.next());
        }
        System.out.println();

        // 3. Одночасний незалежний обхід: касири (вільні місця) + сайт (хронологія)
        EventLogger.log("Task1", "--- Крок 3: Одночасний незалежний обхід двома ітераторами ---");
        SessionIterator cashierIterator = schedule.createAvailableSeatsIterator();
        SessionIterator parallelDayIterator = schedule.createChronologicalDayIterator(today);

        while (cashierIterator.hasNext() || parallelDayIterator.hasNext()) {
            if (cashierIterator.hasNext()) {
                EventLogger.log("AvailableSeatsIterator [Каса]", "Крок обходу: " + cashierIterator.next());
            }
            if (parallelDayIterator.hasNext()) {
                EventLogger.log("ChronologicalIterator [Сайт]", "Крок обходу: " + parallelDayIterator.next());
            }
        }

        EventLogger.log("Task1", "=== ДЕМОНСТРАЦІЮ ЗАВДАННЯ 1 ЗАВЕРШЕНО ===");
    }
}