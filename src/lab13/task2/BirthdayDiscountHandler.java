package lab13.task2;

import lab13.EventLogger;

public class BirthdayDiscountHandler extends DiscountHandler {
    private static final double DISCOUNT_PERCENT = 10.0;

    @Override
    public void handle(TicketOrder order) {
        EventLogger.log("BirthdayDiscountHandler", "Отримано замовлення клієнта [" + order.getClientName() + "] на перевірку дня народження");

        if (order.isBirthday()) {
            order.applyPercentDiscount("Знижка іменинника", DISCOUNT_PERCENT);
            EventLogger.log("BirthdayDiscountHandler", "Оброблено: застосовано знижку іменинника 10% — передача далі");
        } else {
            EventLogger.log("BirthdayDiscountHandler", "Умова дня народження не виконана — передача далі без змін");
        }

        passToNext(order);
    }
}