package lab16.task1;

import java.time.LocalDate;
import java.time.LocalTime;

public class MovieSession {
    private final String hallName;
    private final LocalDate date;
    private final LocalTime time;
    private final String movieTitle;
    private final int availableSeats;

    public MovieSession(String hallName, LocalDate date, LocalTime time, String movieTitle, int availableSeats) {
        this.hallName = hallName;
        this.date = date;
        this.time = time;
        this.movieTitle = movieTitle;
        this.availableSeats = availableSeats;
    }

    public String getHallName() {
        return hallName;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    @Override
    public String toString() {
        return String.format("%s %s | Зал «%s» | «%s» (вільних місць: %d)",
                date, time, hallName, movieTitle, availableSeats);
    }
}