package lab14.task1;

public class ScreeningSelector extends OrderFormElement {
    private ScreeningFormat format = ScreeningFormat.TWO_D;

    public ScreeningSelector(OrderMediator mediator) {
        super("Сеанс", mediator);
    }

    public ScreeningFormat getFormat() {
        return format;
    }

    public void select(ScreeningFormat format) {
        this.format = format;
        notifyChanged();
    }
}
