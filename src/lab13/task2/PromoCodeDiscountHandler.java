package lab13.task2;

import lab13.EventLogger;

public class PromoCodeDiscountHandler extends DiscountHandler {
    private static final String VALID_PROMO = "KADR20";
    private static final double DISCOUNT_PERCENT = 20.0;

    @Override
    public void handle(TicketOrder order) {
        EventLogger.log("PromoCodeDiscountHandler", "Отримано замовлення клієнта [" + order.getClientName() + "] на перевірку промокоду");

        if (order.getPromoCode() != null && VALID_PROMO.equalsIgnoreCase(order.getPromoCode())) {
            order.applyPercentDiscount("Промокод " + VALID_PROMO, DISCOUNT_PERCENT);
            EventLogger.log("PromoCodeDiscountHandler",
                    "Оброблено: застосовано знижку 20% за промокодом. За правилами промокод не поєднується з іншими знижками — обробку зупинено");
            return; // Зупиняємо подальшу передачу по ланцюгу
        }

        EventLogger.log("PromoCodeDiscountHandler", "Промокод відсутній або недійсний — передача замовлення далі по ланцюгу");
        passToNext(order);
    }
}