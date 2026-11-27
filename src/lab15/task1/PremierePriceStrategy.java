package lab15.task1;

import java.math.BigDecimal;

public class PremierePriceStrategy implements TicketPriceStrategy {
    @Override
    public BigDecimal calculate(BigDecimal basePrice, double occupancy) {
        return basePrice.multiply(BigDecimal.valueOf(1.50));
    }

    @Override
    public String getName() {
        return "прем'єра";
    }
}
