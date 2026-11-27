package lab15.task1;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class TicketScreening {
    private TicketPriceStrategy priceStrategy;
    private final double occupancy;

    public TicketScreening(TicketPriceStrategy priceStrategy, double occupancy) {
        this.priceStrategy = priceStrategy;
        this.occupancy = occupancy;
    }

    public void setPriceStrategy(TicketPriceStrategy priceStrategy) {
        if (priceStrategy == null) {
            throw new IllegalArgumentException("Стратегія ціноутворення не може бути порожньою");
        }
        this.priceStrategy = priceStrategy;
    }

    public BigDecimal calculateTicketPrice(BigDecimal basePrice) {
        return priceStrategy.calculate(basePrice, occupancy)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public String getPriceStrategyName() {
        return priceStrategy.getName();
    }
}
