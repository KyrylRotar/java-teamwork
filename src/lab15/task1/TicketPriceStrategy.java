package lab15.task1;

import java.math.BigDecimal;

public interface TicketPriceStrategy {
    BigDecimal calculate(BigDecimal basePrice, double occupancy);

    String getName();
}
