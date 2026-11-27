package lab15.task2;

public class UsedState implements OrderState {
    @Override
    public String getName() {
        return "використано";
    }

    @Override
    public String changeSeats(TicketOrder order, int seats) {
        return "Відмова: використаний квиток змінити неможливо";
    }

    @Override
    public String refund(TicketOrder order) {
        return "Відмова: для використаного квитка повернення неможливе";
    }

    @Override
    public String enterHall(TicketOrder order) {
        return "Відмова: квиток уже використано";
    }

    @Override
    public String reserve(TicketOrder order) {
        return "Відмова: використане замовлення не можна бронювати";
    }

    @Override
    public String pay(TicketOrder order) {
        return "Відмова: квиток уже оплачено";
    }

    @Override
    public String expireReservation(TicketOrder order) {
        return "Відмова: у використаного квитка немає бронювання";
    }

    @Override
    public String cancel(TicketOrder order) {
        return "Відмова: використане замовлення скасувати неможливо";
    }
}
