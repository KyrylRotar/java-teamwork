package lab15.task3;

import lab15.EventLogger;

public class VipSessionClosing extends SessionClosingProcess {
    public VipSessionClosing(String hallName, String movieTitle) {
        super(hallName, movieTitle);
    }

    @Override
    protected String getSessionType() {
        return "VipSessionClosing";
    }

    @Override
    protected void performSpecialService() {
        EventLogger.log(getSessionType(),
                "Додатковий етап (VIP): Заміна індивідуальних пледів та збір посуду з бару біля крісел");
    }
}