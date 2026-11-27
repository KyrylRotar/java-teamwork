package lab14.task1;

public class PaymentButton extends OrderFormElement {
    private boolean enabled;

    public PaymentButton(OrderMediator mediator) {
        super("Кнопка оплати", mediator);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void press() {
        if (!enabled) {
            throw new IllegalStateException("Оплату неможливо активувати без вибраних місць");
        }
        System.out.println("Оплата для замовлення оформлена");
    }
}
