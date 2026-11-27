package lab14.task1;

public abstract class OrderFormElement {
    protected OrderMediator mediator;
    protected final String name;

    protected OrderFormElement(String name, OrderMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    public String getName() {
        return name;
    }

    public void setMediator(OrderMediator mediator) {
        this.mediator = mediator;
    }

    protected void notifyChanged() {
        mediator.elementChanged(this);
    }
}
