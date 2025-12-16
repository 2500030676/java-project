import java.io.FileWriter;
import java.util.*;
import java.util.stream.Collectors;

public class Portfolio {
    private Map<String, List<Trade>> tradeMap = new HashMap<>();
    private ValuationService valuation = new SimpleValuation();

    // Add trade
    public void addTrade(Trade t) throws InvalidTradeException {
        if (t.qty <= 0 || t.buyPrice <= 0) {
            throw new InvalidTradeException("Quantity and Buy Price must be positive.");
        }
        tradeMap.computeIfAbsent(t.symbol, k -> new ArrayList<>()).add(t);
    }

    // Show holdings
    public void showHoldings() {
        System.out.println("\nYour Holdings:");
        tradeMap.forEach((symbol, trades) -> {
            double avg = valuation.calculateAverageBuyPrice(trades);
            double qty = trades.stream().mapToDouble(tr -> tr.qty).sum();
            System.out.printf("%s | Qty: %.2f | Avg Buy: %.2f\n", symbol, qty, avg);
        });
    }

    // Export PNL
    public void exportPNL() throws Exception {
        FileWriter fw = new FileWriter("pnl_report.csv");
        fw.write("Symbol,Qty,AvgBuy,CurrentPrice,PNL,Profit%\n");

        List<String> sorted = tradeMap.keySet().stream()
                .sorted((s1, s2) -> {
                    double pnl1 = valuation.calculatePNL(tradeMap.get(s1), tradeMap.get(s1).get(0).buyPrice + 10);
                    double pnl2 = valuation.calculatePNL(tradeMap.get(s2), tradeMap.get(s2).get(0).buyPrice + 10);
                    return Double.compare(pnl2, pnl1);
                }).collect(Collectors.toList());

        for (String symbol : sorted) {
            List<Trade> trades = tradeMap.get(symbol);
            double avg = valuation.calculateAverageBuyPrice(trades);
            double qty = trades.stream().mapToDouble(t -> t.qty).sum();
            double currentPrice = avg + 10; // dummy price
            double pnl = valuation.calculatePNL(trades, currentPrice);
            double profitPct = (pnl / (avg * qty)) * 100;

            fw.write(symbol + "," + qty + "," + avg + "," + currentPrice + "," + pnl + "," + profitPct + "%\n");
        }
        fw.close();
        System.out.println("PNL exported to pnl_report.csv");
    }
}