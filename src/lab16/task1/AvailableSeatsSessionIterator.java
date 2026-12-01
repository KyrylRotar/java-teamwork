package lab16.task1;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class AvailableSeatsSessionIterator implements SessionIterator {
    private final List<MovieSession> availableSessions;
    private int position = 0;

    public AvailableSeatsSessionIterator(List<MovieSession> allSessions) {
        this.availableSessions = allSessions.stream()
                .filter(s -> s.getAvailableSeats() > 0)
                .sorted(Comparator.comparing(MovieSession::getDate).thenComparing(MovieSession::getTime))
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasNext() {
        return position < availableSessions.size();
    }

    @Override
    public MovieSession next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Більше немає сеансів із вільними місцями");
        }
        return availableSessions.get(position++);
    }
}