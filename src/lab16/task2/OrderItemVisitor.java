package lab16.task2;

public interface OrderItemVisitor {
    void visitTicket(TicketItem ticket);
    void visitDrink(DrinkItem drink);
    void visitPopcorn(PopcornItem popcorn);
    void visitGlasses3D(Glasses3DItem glasses);
    void visitGiftCertificate(GiftCertificateItem certificate);
}