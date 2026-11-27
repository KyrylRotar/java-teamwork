package lab15.task2;

public class PaidState implements OrderState {
    @Override
    public String getName() {
        return "оплачено";
    }

    @Override
    public String changeSeats(TicketOrder order, int seats) {
        return "Відмова: змінити місця можна лише в кошику";
    }

    @Override
    public String refund(TicketOrder order) {
        if (order.isScreeningStarted()) {
            return "Відмова: повернути гроші після початку сеансу неможливо";
        }
        order.setState(new CancelledState());
        return "Оплату повернено";
    }

    @Override
    public String enterHall(TicketOrder order) {
        order.setState(new UsedState());
        return "Квиток прийнято, замовлення використано";
    }

    @Override
    public String reserve(TicketOrder order) {
        return "Помилка: замовлення вже оплачено";
    }

    @Override
    public String pay(TicketOrder order) {
        return "Помилка: замовлення вже оплачено";
    }

    @Override
    public String expireReservation(TicketOrder order) {
        return "Помилка: у оплаченого замовлення немає бронювання";
    }

    @Override
    public String cancel(TicketOrder order) {
        if (order.isScreeningStarted()) {
            return "Відмова: сеанс почався, скасування та повернення недоступні";
        }
        order.setState(new CancelledState());
        return "Оплачене замовлення скасовано";
    }
}
