package lab13.task2;

import lab13.EventLogger;

public class SeniorDiscountHandler extends DiscountHandler {
    private static final double DISCOUNT_PERCENT = 12.0;

    @Override
    public void handle(TicketOrder order) {
        EventLogger.log("SeniorDiscountHandler", "Отримано замовлення клієнта [" + order.getClientName() + "] на перевірку пенсійного посвідчення");

        if (order.isSenior()) {
            order.applyPercentDiscount("Пенсійна знижка", DISCOUNT_PERCENT);
            EventLogger.log("SeniorDiscountHandler", "Оброблено: застосовано знижку для пенсіонерів 12% — передача далі");
        } else {
            EventLogger.log("SeniorDiscountHandler", "Клієнт не є пенсіонером — передача далі без змін");
        }

        passToNext(order);
    }
}