package lab15.task2;

import lab15.EventLogger;

public class TicketOrder {
    private OrderState state;
    private int seats;
    private boolean screeningStarted;
    private boolean reservationExpired;

    public TicketOrder(int seats) {
        this.seats = seats;
        this.state = new CartState();
        logState("замовлення створено");
    }

    public void setState(OrderState state) {
        this.state = state;
        logState("перехід до стану «" + state.getName() + "»");
    }

    public void setSeats(int seats) {
        this.seats = seats;
    }

    public int getSeats() {
        return seats;
    }

    public void setScreeningStarted(boolean screeningStarted) {
        this.screeningStarted = screeningStarted;
    }

    public boolean isScreeningStarted() {
        return screeningStarted;
    }

    public void setReservationExpired(boolean reservationExpired) {
        this.reservationExpired = reservationExpired;
    }

    public boolean isReservationExpired() {
        return reservationExpired;
    }

    public String getStateName() {
        return state.getName();
    }

    public String changeSeats(int seats) {
        return state.changeSeats(this, seats);
    }

    public String refund() {
        return state.refund(this);
    }

    public String enterHall() {
        return state.enterHall(this);
    }

    public String reserve() {
        return state.reserve(this);
    }

    public String pay() {
        return state.pay(this);
    }

    public String expireReservation() {
        return state.expireReservation(this);
    }

    public void simulateReservationExpiration() {
        setReservationExpired(true);
    }

    public String cancel() {
        return state.cancel(this);
    }

    private void logState(String message) {
        EventLogger.log("TicketOrder", message);
    }
}
