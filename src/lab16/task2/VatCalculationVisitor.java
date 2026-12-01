package lab16.task2;

import lab16.EventLogger;

public class VatCalculationVisitor implements OrderItemVisitor {
    private double totalVat = 0.0;

    @Override
    public void visitTicket(TicketItem ticket) {
        // Пільгова ставка 7% на культурні заходи та кінопокази
        double vat = round(ticket.getPrice() * 0.07);
        totalVat += vat;
        EventLogger.log("VatCalculationVisitor", ticket.getName() + " -> ставка ПДВ 7% = " + String.format("%.2f грн", vat));
    }

    @Override
    public void visitDrink(DrinkItem drink) {
        double vat = round(drink.getPrice() * 0.20);
        totalVat += vat;
        EventLogger.log("VatCalculationVisitor", drink.getName() + " -> ставка ПДВ 20% = " + String.format("%.2f грн", vat));
    }

    @Override
    public void visitPopcorn(PopcornItem popcorn) {
        double vat = round(popcorn.getPrice() * 0.20);
        totalVat += vat;
        EventLogger.log("VatCalculationVisitor", popcorn.getName() + " -> ставка ПДВ 20% = " + String.format("%.2f грн", vat));
    }

    @Override
    public void visitGlasses3D(Glasses3DItem glasses) {
        double vat = round(glasses.getPrice() * 0.20);
        totalVat += vat;
        EventLogger.log("VatCalculationVisitor", glasses.getName() + " -> ставка ПДВ 20% = " + String.format("%.2f грн", vat));
    }

    @Override
    public void visitGiftCertificate(GiftCertificateItem certificate) {
        // Продаж подарункового сертифіката не оподатковується ПДВ до моменту отоварення (0%)
        EventLogger.log("VatCalculationVisitor", certificate.getName() + " -> без ПДВ (0%) = 0.00 грн");
    }

    public double getTotalVat() {
        return round(totalVat);
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}