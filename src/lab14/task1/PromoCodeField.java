package lab14.task1;

public class PromoCodeField extends OrderFormElement {
    private String code = "";

    public PromoCodeField(OrderMediator mediator) {
        super("Промокод", mediator);
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code == null ? "" : code.trim();
        notifyChanged();
    }
}
