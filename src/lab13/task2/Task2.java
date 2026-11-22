package lab13.task2;

import lab13.EventLogger;

public class Task2 {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        EventLogger.log("Task2", "=== ДЕМОНСТРАЦІЯ ЗАВДАННЯ 2: ЗАСТОСУВАННЯ ЗНИЖОК (CHAIN OF RESPONSIBILITY) ===");

        // Формуємо базовий ланцюг знижок: Промокод -> Студентська -> День народження -> Постійний клієнт
        DiscountHandler promoHandler = new PromoCodeDiscountHandler();
        DiscountHandler studentHandler = new StudentDiscountHandler();
        DiscountHandler birthdayHandler = new BirthdayDiscountHandler();
        DiscountHandler loyaltyHandler = new LoyaltyDiscountHandler();

        promoHandler
                .setNext(studentHandler)
                .setNext(birthdayHandler)
                .setNext(loyaltyHandler);

        // 1. Замовлення студента без промокоду отримує студентську знижку
        EventLogger.log("Task2", "--- Крок 1: Замовлення студента без промокоду ---");
        TicketOrder studentOrder = new TicketOrder("Олена (студентка)", 200.0, null, true, false, false, false);
        promoHandler.handle(studentOrder);
        printOrderSummary(studentOrder);
        System.out.println();

        // 2. Замовлення з промокодом отримує лише знижку промокоду, решта правил не застосовуються
        EventLogger.log("Task2", "--- Крок 2: Замовлення студента-іменинника з промокодом KADR20 ---");
        TicketOrder promoOrder = new TicketOrder("Максим (промокод + студент + ДН)", 200.0, "KADR20", true, true, true, false);
        promoHandler.handle(promoOrder);
        printOrderSummary(promoOrder);
        System.out.println();

        // 3. Додати знижку для пенсіонерів і показати її роботу в ланцюгу
        EventLogger.log("Task2", "--- Крок 3: Динамічне додавання знижки для пенсіонерів у ланцюг ---");
        DiscountHandler seniorHandler = new SeniorDiscountHandler();
        loyaltyHandler.setNext(seniorHandler);

        TicketOrder seniorOrder = new TicketOrder("Петро Іванович (пенсіонер + постійний клієнт)", 200.0, null, false, false, true, true);
        promoHandler.handle(seniorOrder);
        printOrderSummary(seniorOrder);

        EventLogger.log("Task2", "=== ДЕМОНСТРАЦІЮ ЗАВДАННЯ 2 ЗАВЕРШЕНО ===");
    }

    private static void printOrderSummary(TicketOrder order) {
        EventLogger.log("Task2", String.format(
                "Підсумок для [%s]: початкова ціна = %.2f грн | застосовано: %s | до сплати = %.2f грн",
                order.getClientName(),
                order.getInitialPrice(),
                order.getAppliedDiscounts().isEmpty() ? "без знижок" : order.getAppliedDiscounts(),
                order.getFinalPrice()
        ));
    }
}