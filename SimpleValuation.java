// Strategy implementation
import java.util.List;

public class SimpleValuation implements ValuationService {

    @Override
    public double calculateAverageBuyPrice(List<Trade> trades) {
        double totalCost = 0, totalQty = 0;
        for (Trade t : trades) {
            totalCost += t.buyPrice * t.qty;
            totalQty += t.qty;
        }
        return totalQty == 0 ? 0 : totalCost / totalQty;
    }

    @Override
    public double calculatePNL(List<Trade> trades, double currentPrice) {
        double avg = calculateAverageBuyPrice(trades);
        double totalQty = trades.stream().mapToDouble(t -> t.qty).sum();
        return (currentPrice - avg) * totalQty;
    }
}
