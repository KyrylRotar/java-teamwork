package lab15.task3;

public class TwoDSessionClosing extends SessionClosingProcess {
    public TwoDSessionClosing(String hallName, String movieTitle) {
        super(hallName, movieTitle);
    }

    @Override
    protected String getSessionType() {
        return "TwoDSessionClosing";
    }
}