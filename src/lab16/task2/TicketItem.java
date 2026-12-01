package lab16.task2;

public class TicketItem implements OrderItem {
    private final String movieTitle;
    private final String seatInfo;
    private final double price;

    public TicketItem(String movieTitle, String seatInfo, double price) {
        this.movieTitle = movieTitle;
        this.seatInfo = seatInfo;
        this.price = price;
    }

    @Override
    public String getName() {
        return "Квиток «" + movieTitle + "» (" + seatInfo + ")";
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void accept(OrderItemVisitor visitor) {
        visitor.visitTicket(this);
    }
}