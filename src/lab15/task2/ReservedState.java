package lab15.task2;

public class ReservedState implements OrderState {
    private static final long RESERVATION_MILLIS = 15 * 60 * 1000;
    private final long reservedAtMillis;

    public ReservedState(long reservedAtMillis) {
        this.reservedAtMillis = reservedAtMillis;
    }

    @Override
    public String getName() {
        return "місця заброньовано";
    }

    @Override
    public String changeSeats(TicketOrder order, int seats) {
        if (seats < 1) {
            return "Помилка: замовлення має містити хоча б одне місце";
        }
        return "Відмова: змінити місця можна лише в кошику";
    }

    @Override
    public String refund(TicketOrder order) {
        return "Помилка: бронювання ще не оплачено";
    }

    @Override
    public String enterHall(TicketOrder order) {
        return "Відмова: квиток ще не оплачено";
    }

    @Override
    public String reserve(TicketOrder order) {
        return "Помилка: місця вже заброньовано";
    }

    @Override
    public String pay(TicketOrder order) {
        checkExpiration(order);
        if (order.isReservationExpired()) {
            return "Відмова: бронювання минуло";
        }
        order.setState(new PaidState());
        return "Замовлення оплачено";
    }

    @Override
    public String expireReservation(TicketOrder order) {
        checkExpiration(order);
        if (!order.isReservationExpired()) {
            return "Бронювання ще активне";
        }
        order.setState(new CancelledState());
        return "Бронювання скасовано через спливання 15 хвилин";
    }

    @Override
    public String cancel(TicketOrder order) {
        order.setState(new CancelledState());
        return "Бронювання скасовано";
    }

    private void checkExpiration(TicketOrder order) {
        if (System.currentTimeMillis() - reservedAtMillis >= RESERVATION_MILLIS) {
            order.setReservationExpired(true);
        }
    }
}
