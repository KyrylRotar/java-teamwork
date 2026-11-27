package lab15.task1;

import java.math.BigDecimal;

import lab15.EventLogger;

public final class Task1 {
    private Task1() {
    }

    public static void run() {
        EventLogger.log("Task1", "=== ЦІНОУТВОРЕННЯ КВИТКІВ (STRATEGY) ===");

        BigDecimal basePrice = new BigDecimal("200");
        TicketScreening screening = new TicketScreening(new StandardPriceStrategy(), 0.80);
        printPrice(screening, basePrice);

        screening.setPriceStrategy(new DynamicPriceStrategy());
        printPrice(screening, basePrice);

        screening.setPriceStrategy(new CorporatePriceStrategy());
        printPrice(screening, basePrice);

        screening.setPriceStrategy(new PremierePriceStrategy());
        printPrice(screening, basePrice);
    }

    private static void printPrice(TicketScreening screening, BigDecimal basePrice) {
        EventLogger.log("Task1", screening.getPriceStrategyName()
                + " правило: " + screening.calculateTicketPrice(basePrice) + " грн");
    }
}
