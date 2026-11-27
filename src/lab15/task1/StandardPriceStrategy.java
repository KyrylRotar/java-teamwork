package lab15.task1;

import java.math.BigDecimal;

public class StandardPriceStrategy implements TicketPriceStrategy {
    @Override
    public BigDecimal calculate(BigDecimal basePrice, double occupancy) {
        return basePrice;
    }

    @Override
    public String getName() {
        return "стандартне";
    }
}
