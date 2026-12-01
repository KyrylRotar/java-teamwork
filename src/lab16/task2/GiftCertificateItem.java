package lab16.task2;

public class GiftCertificateItem implements OrderItem {
    private final String code;
    private final double nominalValue;

    public GiftCertificateItem(String code, double nominalValue) {
        this.code = code;
        this.nominalValue = nominalValue;
    }

    @Override
    public String getName() {
        return "Подарунковий сертифікат #" + code;
    }

    @Override
    public double getPrice() {
        return nominalValue;
    }

    @Override
    public void accept(OrderItemVisitor visitor) {
        visitor.visitGiftCertificate(this);
    }
}