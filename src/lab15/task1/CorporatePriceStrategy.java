package lab15.task1;

import java.math.BigDecimal;

public class CorporatePriceStrategy implements TicketPriceStrategy {
    @Override
    public BigDecimal calculate(BigDecimal basePrice, double occupancy) {
        return basePrice.multiply(BigDecimal.valueOf(0.85));
    }

    @Override
    public String getName() {
        return "корпоративне";
    }
}
