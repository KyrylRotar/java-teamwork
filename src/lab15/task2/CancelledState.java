package lab15.task2;

public class CancelledState implements OrderState {
    @Override
    public String getName() {
        return "скасовано";
    }

    @Override
    public String changeSeats(TicketOrder order, int seats) {
        return "Відмова: скасоване замовлення змінити неможливо";
    }

    @Override
    public String refund(TicketOrder order) {
        return "Відмова: скасоване замовлення повернути неможливо";
    }

    @Override
    public String enterHall(TicketOrder order) {
        return "Відмова: скасований квиток не приймається";
    }

    @Override
    public String reserve(TicketOrder order) {
        return "Відмова: скасоване замовлення не можна знову забронювати";
    }

    @Override
    public String pay(TicketOrder order) {
        return "Відмова: скасоване замовлення оплатити неможливо";
    }

    @Override
    public String expireReservation(TicketOrder order) {
        return "Замовлення вже скасовано";
    }

    @Override
    public String cancel(TicketOrder order) {
        return "Замовлення вже скасовано";
    }
}
