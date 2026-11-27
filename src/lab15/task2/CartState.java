package lab15.task2;

public class CartState implements OrderState {
    @Override
    public String getName() {
        return "кошик";
    }

    @Override
    public String changeSeats(TicketOrder order, int seats) {
        if (seats < 1) {
            return "Помилка: замовлення має містити хоча б одне місце";
        }
        order.setSeats(seats);
        return "Місця змінено: " + seats;
    }

    @Override
    public String refund(TicketOrder order) {
        return "Помилка: кошик ще не оплачено, повернення неможливе";
    }

    @Override
    public String enterHall(TicketOrder order) {
        return "Відмова: у кошику немає оплаченого квитка";
    }

    @Override
    public String reserve(TicketOrder order) {
        order.setReservationExpired(false);
        order.setState(new ReservedState(System.currentTimeMillis()));
        return "Місця заброньовано на 15 хвилин";
    }

    @Override
    public String pay(TicketOrder order) {
        return "Помилка: спочатку потрібно забронювати місця";
    }

    @Override
    public String expireReservation(TicketOrder order) {
        order.setReservationExpired(true);
        order.setState(new CancelledState());
        return "Бронювання скасовано через спливання 15 хвилин";
    }

    @Override
    public String cancel(TicketOrder order) {
        order.setState(new CancelledState());
        return "Замовлення скасовано";
    }
}
