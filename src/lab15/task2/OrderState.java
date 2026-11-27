package lab15.task2;

public interface OrderState {
    String getName();

    String changeSeats(TicketOrder order, int seats);

    String refund(TicketOrder order);

    String enterHall(TicketOrder order);

    String reserve(TicketOrder order);

    String pay(TicketOrder order);

    String expireReservation(TicketOrder order);

    String cancel(TicketOrder order);
}
