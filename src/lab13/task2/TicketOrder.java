package lab13.task2;

import java.util.ArrayList;
import java.util.List;

public class TicketOrder {
    private final String clientName;
    private final double initialPrice;
    private double finalPrice;
    private final String promoCode;
    private final boolean isStudent;
    private final boolean isBirthday;
    private final boolean isLoyalClient;
    private final boolean isSenior;
    private final List<String> appliedDiscounts = new ArrayList<>();

    public TicketOrder(
            String clientName,
            double initialPrice,
            String promoCode,
            boolean isStudent,
            boolean isBirthday,
            boolean isLoyalClient,
            boolean isSenior) {
        this.clientName = clientName;
        this.initialPrice = initialPrice;
        this.finalPrice = initialPrice;
        this.promoCode = promoCode;
        this.isStudent = isStudent;
        this.isBirthday = isBirthday;
        this.isLoyalClient = isLoyalClient;
        this.isSenior = isSenior;
    }

    public void applyPercentDiscount(String discountName, double percent) {
        double discountAmount = Math.round(finalPrice * (percent / 100.0) * 100.0) / 100.0;
        finalPrice = Math.round((finalPrice - discountAmount) * 100.0) / 100.0;
        appliedDiscounts.add(discountName + " (-" + (int) percent + "%)");
    }

    public String getClientName() {
        return clientName;
    }

    public double getInitialPrice() {
        return initialPrice;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    public String getPromoCode() {
        return promoCode;
    }

    public boolean isStudent() {
        return isStudent;
    }

    public boolean isBirthday() {
        return isBirthday;
    }

    public boolean isLoyalClient() {
        return isLoyalClient;
    }

    public boolean isSenior() {
        return isSenior;
    }

    public List<String> getAppliedDiscounts() {
        return appliedDiscounts;
    }
}