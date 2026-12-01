package lab16.task2;

import lab16.EventLogger;

public class Task2 {
    public static void main(String[] args) {
        run();
    }

    public static void run() {
        EventLogger.log("Task2", "=== ДЕМОНСТРАЦІЯ ЗАВДАННЯ 2: ОПЕРАЦІЇ НАД ПОЗИЦІЯМИ ЗАМОВЛЕННЯ (VISITOR) ===");

        CustomerOrder order = new CustomerOrder("ORD-2026-404");
        order.addItem(new TicketItem("Дюна: Месія", "Ряд 7, Місце 12", 250.00));
        order.addItem(new PopcornItem("Карамельний", "Великий L", 160.00));
        order.addItem(new DrinkItem("Кола", 500, 65.00));
        order.addItem(new Glasses3DItem("RealD 3D", 45.00));
        order.addItem(new GiftCertificateItem("GIFT-500", 500.00));

        EventLogger.log("Task2", String.format(
                "Стан замовлення #%s до обробки: %d позицій на загальну суму %.2f грн",
                order.getOrderId(), order.getItems().size(), order.getRawTotal()));

        // 1. Розрахунок ПДВ для замовлення з різними позиціями
        EventLogger.log("Task2", "--- Крок 1: Розрахунок ПДВ (VatCalculationVisitor) ---");
        VatCalculationVisitor vatVisitor = new VatCalculationVisitor();
        order.processWithVisitor(vatVisitor);
        EventLogger.log("Task2", "Підсумок після операції ПДВ: загальна сума ПДВ = " + String.format("%.2f грн", vatVisitor.getTotalVat()));
        System.out.println();

        // 2. Нарахування бонусів за те саме замовлення
        EventLogger.log("Task2", "--- Крок 2: Нарахування бонусів (BonusCalculationVisitor) ---");
        BonusCalculationVisitor bonusVisitor = new BonusCalculationVisitor();
        order.processWithVisitor(bonusVisitor);
        EventLogger.log("Task2", "Підсумок після нарахування бонусів: всього нараховано " + bonusVisitor.getTotalBonuses() + " бонусних балів");
        System.out.println();

        // 3. Нова операція «фіскальний чек» одним класом без зміни класів позицій
        EventLogger.log("Task2", "--- Крок 3: Формування фіскального чека (FiscalReceiptVisitor) ---");
        FiscalReceiptVisitor receiptVisitor = new FiscalReceiptVisitor();
        order.processWithVisitor(receiptVisitor);
        receiptVisitor.printReceiptFooter(order.getOrderId());

        EventLogger.log("Task2", "=== ДЕМОНСТРАЦІЮ ЗАВДАННЯ 2 ЗАВЕРШЕНО ===");
    }
}