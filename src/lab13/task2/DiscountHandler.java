package lab13.task2;

import lab13.EventLogger;

public abstract class DiscountHandler {
    protected DiscountHandler nextHandler;

    public DiscountHandler setNext(DiscountHandler nextHandler) {
        this.nextHandler = nextHandler;
        return nextHandler;
    }

    public abstract void handle(TicketOrder order);

    protected void passToNext(TicketOrder order) {
        if (nextHandler != null) {
            nextHandler.handle(order);
        } else {
            EventLogger.log("DiscountChain", "Кінець ланцюга знижок для замовлення клієнта [" + order.getClientName() + "]");
        }
    }
}