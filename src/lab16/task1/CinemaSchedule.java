package lab16.task1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class CinemaSchedule {
    // Структура для основних залів: Зал -> (Дата -> Список сеансів)
    private final Map<String, Map<LocalDate, List<MovieSession>>> mainHallsSchedule = new LinkedHashMap<>();
    // Окреме сховище для п'ятої зали (імітація ускладнення структури зі сценарію)
    private final List<MovieSession> fifthHallSpecialSchedule = new ArrayList<>();

    public void addSession(MovieSession session) {
        if ("Зал №5 (IMAX)".equalsIgnoreCase(session.getHallName())) {
            fifthHallSpecialSchedule.add(session);
        } else {
            mainHallsSchedule
                    .computeIfAbsent(session.getHallName(), k -> new LinkedHashMap<>())
                    .computeIfAbsent(session.getDate(), d -> new ArrayList<>())
                    .add(session);
        }
    }

    // Внутрішній пакетний метод для ітераторів — клієнти його не бачать
    List<MovieSession> extractAllSessions() {
        List<MovieSession> all = new ArrayList<>();
        for (Map<LocalDate, List<MovieSession>> byDate : mainHallsSchedule.values()) {
            for (List<MovieSession> sessions : byDate.values()) {
                all.addAll(sessions);
            }
        }
        all.addAll(fifthHallSpecialSchedule);
        return all;
    }

    public SessionIterator createChronologicalDayIterator(LocalDate targetDate) {
        return new ChronologicalSessionIterator(extractAllSessions(), targetDate);
    }

    public SessionIterator createMovieFilterIterator(String movieTitle) {
        return new MovieFilterSessionIterator(extractAllSessions(), movieTitle);
    }

    public SessionIterator createAvailableSeatsIterator() {
        return new AvailableSeatsSessionIterator(extractAllSessions());
    }
}