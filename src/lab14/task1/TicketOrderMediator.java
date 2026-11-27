package lab14.task1;

public class TicketOrderMediator implements OrderMediator {
    private ScreeningSelector screeningSelector;
    private SeatSelection seatSelection;
    private GlassesSwitch glassesSwitch;
    private PaymentButton paymentButton;
    private PromoCodeField promoCodeField;

    public void register(ScreeningSelector screeningSelector,
                         SeatSelection seatSelection,
                         GlassesSwitch glassesSwitch,
                         PaymentButton paymentButton,
                         PromoCodeField promoCodeField) {
        this.screeningSelector = screeningSelector;
        this.seatSelection = seatSelection;
        this.glassesSwitch = glassesSwitch;
        this.paymentButton = paymentButton;
        this.promoCodeField = promoCodeField;

        screeningSelector.setMediator(this);
        seatSelection.setMediator(this);
        glassesSwitch.setMediator(this);
        paymentButton.setMediator(this);
        promoCodeField.setMediator(this);

        updateForm();
    }

    @Override
    public void elementChanged(OrderFormElement element) {
        if (element == screeningSelector
                && screeningSelector.getFormat() == ScreeningFormat.TWO_D) {
            seatSelection.reset();
        }
        updateForm();
    }

    private void updateForm() {
        boolean isThreeD = screeningSelector.getFormat() == ScreeningFormat.THREE_D;
        glassesSwitch.setVisible(isThreeD);

        boolean canPay = seatSelection.getTicketCount() > 0;
        paymentButton.setEnabled(canPay);

        System.out.println("Координатор: сеанс=" + screeningSelector.getFormat().getLabel()
                + ", місць=" + seatSelection.getTicketCount()
                + ", окуляри=" + (glassesSwitch.isVisible() ? "показано" : "приховано")
                + ", оплата=" + (paymentButton.isEnabled() ? "активна" : "неактивна"));
    }
}
