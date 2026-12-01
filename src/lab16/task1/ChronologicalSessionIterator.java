package lab16.task1;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class ChronologicalSessionIterator implements SessionIterator {
    private final List<MovieSession> sortedSessions;
    private int position = 0;

    public ChronologicalSessionIterator(List<MovieSession> allSessions, LocalDate targetDate) {
        this.sortedSessions = allSessions.stream()
                .filter(s -> s.getDate().equals(targetDate))
                .sorted(Comparator.comparing(MovieSession::getTime).thenComparing(MovieSession::getHallName))
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasNext() {
        return position < sortedSessions.size();
    }

    @Override
    public MovieSession next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Більше немає сеансів на обраний день");
        }
        return sortedSessions.get(position++);
    }
}