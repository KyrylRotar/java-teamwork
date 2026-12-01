package lab16.task1;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

public class MovieFilterSessionIterator implements SessionIterator {
    private final List<MovieSession> filteredSessions;
    private int position = 0;

    public MovieFilterSessionIterator(List<MovieSession> allSessions, String movieTitle) {
        this.filteredSessions = allSessions.stream()
                .filter(s -> s.getMovieTitle().equalsIgnoreCase(movieTitle))
                .sorted(Comparator.comparing(MovieSession::getDate).thenComparing(MovieSession::getTime))
                .collect(Collectors.toList());
    }

    @Override
    public boolean hasNext() {
        return position < filteredSessions.size();
    }

    @Override
    public MovieSession next() {
        if (!hasNext()) {
            throw new NoSuchElementException("Більше немає сеансів для цього фільму");
        }
        return filteredSessions.get(position++);
    }
}