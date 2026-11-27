package lab15.task1;

import java.math.BigDecimal;

public class DynamicPriceStrategy implements TicketPriceStrategy {
    @Override
    public BigDecimal calculate(BigDecimal basePrice, double occupancy) {
        if (occupancy < 0) {
            throw new IllegalArgumentException("Заповненість не може бути від'ємною");
        }
        if (occupancy > 1) {
            throw new IllegalArgumentException("Заповненість не може перевищувати 100%");
        }
        if (occupancy >= 0.80) {
            return basePrice.multiply(BigDecimal.valueOf(1.20));
        }
        if (occupancy >= 0.50) {
            return basePrice.multiply(BigDecimal.valueOf(1.10));
        }
        return basePrice.multiply(BigDecimal.valueOf(0.90));
    }

    @Override
    public String getName() {
        return "динамічне";
    }
}
