package lab16.task2;

public class PopcornItem implements OrderItem {
    private final String flavor;
    private final String size;
    private final double price;

    public PopcornItem(String flavor, String size, double price) {
        this.flavor = flavor;
        this.size = size;
        this.price = price;
    }

    @Override
    public String getName() {
        return "Попкорн «" + flavor + "» (" + size + ")";
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void accept(OrderItemVisitor visitor) {
        visitor.visitPopcorn(this);
    }
}