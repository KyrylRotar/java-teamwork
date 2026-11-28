package lab15.task3;

import lab15.EventLogger;

public class ThreeDSessionClosing extends SessionClosingProcess {
    private final int glassesIssued;

    public ThreeDSessionClosing(String hallName, String movieTitle, int glassesIssued) {
        super(hallName, movieTitle);
        this.glassesIssued = glassesIssued;
    }

    @Override
    protected String getSessionType() {
        return "ThreeDSessionClosing";
    }

    @Override
    protected void performSpecialService() {
        EventLogger.log(getSessionType(),
                "Додатковий етап (3D): Збір та дезінфекція " + glassesIssued + " пар 3D-окулярів на виході із залу");
    }
}