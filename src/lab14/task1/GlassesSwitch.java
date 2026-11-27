package lab14.task1;

public class GlassesSwitch extends OrderFormElement {
    private boolean visible;
    private boolean selected;

    public GlassesSwitch(OrderMediator mediator) {
        super("Перемикач 3D-окулярів", mediator);
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isSelected() {
        return selected;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
        if (!visible) {
            selected = false;
        }
    }

    public void toggle(boolean selected) {
        this.selected = visible && selected;
        notifyChanged();
    }
}
