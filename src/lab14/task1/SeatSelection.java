package lab14.task1;

public class SeatSelection extends OrderFormElement {
    private int ticketCount;

    public SeatSelection(OrderMediator mediator) {
        super("Кількість квитків", mediator);
    }

    public int getTicketCount() {
        return ticketCount;
    }

    public void selectSeats(int ticketCount) {
        if (ticketCount < 0) {
            throw new IllegalArgumentException("Кількість квитків не може бути від'ємною");
        }
        this.ticketCount = ticketCount;
        notifyChanged();
    }

    public void reset() {
        ticketCount = 0;
    }
}
