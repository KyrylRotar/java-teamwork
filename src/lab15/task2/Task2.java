package lab15.task2;

import lab15.EventLogger;

public final class Task2 {
    private Task2() {
    }

    public static void run() {
        EventLogger.log("Task2", "=== СТАН ЗАМОВЛЕННЯ (STATE) ===");

        TicketOrder completedOrder = new TicketOrder(1);
        logResult(completedOrder.changeSeats(2));
        logResult(completedOrder.reserve());
        logResult(completedOrder.changeSeats(3));
        logResult(completedOrder.enterHall());
        logResult(completedOrder.pay());
        logResult(completedOrder.enterHall());
        logResult(completedOrder.enterHall());

        TicketOrder cancelledOrder = new TicketOrder(1);
        logResult(cancelledOrder.reserve());
        cancelledOrder.simulateReservationExpiration();
        logResult(cancelledOrder.expireReservation());
        logResult(cancelledOrder.enterHall());

        TicketOrder unpaidOrder = new TicketOrder(1);
        logResult(unpaidOrder.enterHall());
    }

    private static void logResult(String result) {
        EventLogger.log("Task2", result);
    }
}
