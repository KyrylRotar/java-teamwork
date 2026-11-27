package lab14.task1;

public final class Task1 {
    private Task1() {
    }

    public static void run() {
        System.out.println("=== ФОРМА ОФОРМЛЕННЯ ЗАМОВЛЕННЯ (MEDIATOR) ===");

        TicketOrderMediator mediator = new TicketOrderMediator();
        ScreeningSelector screening = new ScreeningSelector(mediator);
        SeatSelection seats = new SeatSelection(mediator);
        GlassesSwitch glasses = new GlassesSwitch(mediator);
        PaymentButton payment = new PaymentButton(mediator);
        PromoCodeField promo = new PromoCodeField(mediator);

        mediator.register(screening, seats, glasses, payment, promo);

        System.out.println("\n1. Обрати 3D-сеанс");
        screening.select(ScreeningFormat.THREE_D);

        System.out.println("\n2. Обрати 2 місця");
        seats.selectSeats(2);
        glasses.toggle(true);

        System.out.println("\n3. Змінити сеанс на 2D");
        screening.select(ScreeningFormat.TWO_D);

        try {
            payment.press();
        } catch (IllegalStateException e) {
            System.out.println("Очікувана перевірка: " + e.getMessage());
        }
    }
}
