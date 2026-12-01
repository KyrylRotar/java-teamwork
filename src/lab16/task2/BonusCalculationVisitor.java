package lab16.task2;

import lab16.EventLogger;

public class BonusCalculationVisitor implements OrderItemVisitor {
    private int totalBonuses = 0;

    @Override
    public void visitTicket(TicketItem ticket) {
        int bonuses = (int) (ticket.getPrice() * 0.10); // 10% бонусами
        totalBonuses += bonuses;
        EventLogger.log("BonusCalculationVisitor", ticket.getName() + " -> нараховано " + bonuses + " бонусів (10%)");
    }

    @Override
    public void visitDrink(DrinkItem drink) {
        int bonuses = (int) (drink.getPrice() * 0.05); // 5% бонусами
        totalBonuses += bonuses;
        EventLogger.log("BonusCalculationVisitor", drink.getName() + " -> нараховано " + bonuses + " бонусів (5%)");
    }

    @Override
    public void visitPopcorn(PopcornItem popcorn) {
        int bonuses = (int) (popcorn.getPrice() * 0.15); // 15% бонусами на попкорн
        totalBonuses += bonuses;
        EventLogger.log("BonusCalculationVisitor", popcorn.getName() + " -> нараховано " + bonuses + " бонусів (15%)");
    }

    @Override
    public void visitGlasses3D(Glasses3DItem glasses) {
        int bonuses = 5; // фіксовані 5 бонусів
        totalBonuses += bonuses;
        EventLogger.log("BonusCalculationVisitor", glasses.getName() + " -> нараховано фіксовано " + bonuses + " бонусів");
    }

    @Override
    public void visitGiftCertificate(GiftCertificateItem certificate) {
        EventLogger.log("BonusCalculationVisitor", certificate.getName() + " -> бонуси за купівлю сертифіката не нараховуються (0)");
    }

    public int getTotalBonuses() {
        return totalBonuses;
    }
}