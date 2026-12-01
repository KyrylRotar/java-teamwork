package lab16.task2;

import java.util.ArrayList;
import java.util.List;

public class CustomerOrder {
    private final String orderId;
    private final List<OrderItem> items = new ArrayList<>();

    public CustomerOrder(String orderId) {
        this.orderId = orderId;
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public String getOrderId() {
        return orderId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public double getRawTotal() {
        return items.stream().mapToDouble(OrderItem::getPrice).sum();
    }

    public void processWithVisitor(OrderItemVisitor visitor) {
        for (OrderItem item : items) {
            item.accept(visitor);
        }
    }
}