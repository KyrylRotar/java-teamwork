package lab13.task2;

import lab13.EventLogger;

public class StudentDiscountHandler extends DiscountHandler {
    private static final double DISCOUNT_PERCENT = 15.0;

    @Override
    public void handle(TicketOrder order) {
        EventLogger.log("StudentDiscountHandler", "Отримано замовлення клієнта [" + order.getClientName() + "] на перевірку студентського квитка");

        if (order.isStudent()) {
            order.applyPercentDiscount("Студентська знижка", DISCOUNT_PERCENT);
            EventLogger.log("StudentDiscountHandler", "Оброблено: застосовано студентську знижку 15% — передача далі");
        } else {
            EventLogger.log("StudentDiscountHandler", "Клієнт не є студентом — передача далі без змін");
        }

        passToNext(order);
    }
}