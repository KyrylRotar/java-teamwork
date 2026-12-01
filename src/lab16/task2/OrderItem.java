package lab16.task2;

public interface OrderItem {
    String getName();
    double getPrice();
    void accept(OrderItemVisitor visitor);
}