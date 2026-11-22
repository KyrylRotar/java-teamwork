package lab13.task2;

import lab13.EventLogger;

public class LoyaltyDiscountHandler extends DiscountHandler {
    private static final double DISCOUNT_PERCENT = 5.0;

    @Override
    public void handle(TicketOrder order) {
        EventLogger.log("LoyaltyDiscountHandler", "Отримано замовлення клієнта [" + order.getClientName() + "] на перевірку картки лояльності");

        if (order.isLoyalClient()) {
            order.applyPercentDiscount("Постійний клієнт", DISCOUNT_PERCENT);
            EventLogger.log("LoyaltyDiscountHandler", "Оброблено: застосовано знижку постійного клієнта 5% — передача далі");
        } else {
            EventLogger.log("LoyaltyDiscountHandler", "Немає статусу постійного клієнта — передача далі без змін");
        }

        passToNext(order);
    }
}