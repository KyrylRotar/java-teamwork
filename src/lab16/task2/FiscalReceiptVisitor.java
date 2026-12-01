package lab16.task2;

import java.util.ArrayList;
import java.util.List;
import lab16.EventLogger;

public class FiscalReceiptVisitor implements OrderItemVisitor {
    private final List<String> receiptLines = new ArrayList<>();
    private double totalSum = 0.0;

    @Override
    public void visitTicket(TicketItem ticket) {
        addLine("КІНОКВИТОК", ticket.getName(), ticket.getPrice(), "ПДВ 7%");
    }

    @Override
    public void visitDrink(DrinkItem drink) {
        addLine("БАР/НАПОЇ", drink.getName(), drink.getPrice(), "ПДВ 20%");
    }

    @Override
    public void visitPopcorn(PopcornItem popcorn) {
        addLine("БАР/СНЕКИ", popcorn.getName(), popcorn.getPrice(), "ПДВ 20%");
    }

    @Override
    public void visitGlasses3D(Glasses3DItem glasses) {
        addLine("АКСЕСУАРИ", glasses.getName(), glasses.getPrice(), "ПДВ 20%");
    }

    @Override
    public void visitGiftCertificate(GiftCertificateItem certificate) {
        addLine("СЕРТИФІКАТ", certificate.getName(), certificate.getPrice(), "БЕЗ ПДВ");
    }

    private void addLine(String category, String name, double price, String taxCode) {
        totalSum += price;
        String line = String.format("[%s] %s — %.2f грн (%s)", category, name, price, taxCode);
        receiptLines.add(line);
        EventLogger.log("FiscalReceiptVisitor", "Додано рядок фіскального чека: " + line);
    }

    public void printReceiptFooter(String orderId) {
        EventLogger.log("FiscalReceiptVisitor",
                String.format("ФІСКАЛЬНИЙ ЧЕК #%s сформовано | Позицій: %d | РАЗОМ ДО СПЛАТИ: %.2f грн",
                        orderId, receiptLines.size(), totalSum));
    }
}