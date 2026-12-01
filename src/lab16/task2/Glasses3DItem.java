package lab16.task2;

public class Glasses3DItem implements OrderItem {
    private final String model;
    private final double price;

    public Glasses3DItem(String model, double price) {
        this.model = model;
        this.price = price;
    }

    @Override
    public String getName() {
        return "3D-окуляри (" + model + ")";
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void accept(OrderItemVisitor visitor) {
        visitor.visitGlasses3D(this);
    }
}