package lab16.task2;

public class DrinkItem implements OrderItem {
    private final String drinkName;
    private final int volumeMl;
    private final double price;

    public DrinkItem(String drinkName, int volumeMl, double price) {
        this.drinkName = drinkName;
        this.volumeMl = volumeMl;
        this.price = price;
    }

    @Override
    public String getName() {
        return "Напій «" + drinkName + "» (" + volumeMl + " мл)";
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void accept(OrderItemVisitor visitor) {
        visitor.visitDrink(this);
    }
}