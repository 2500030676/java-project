// Trade entity
public class Trade {
    String symbol;
    double qty;
    double buyPrice;

    public Trade(String symbol, double qty, double buyPrice) {
        this.symbol = symbol;
        this.qty = qty;
        this.buyPrice = buyPrice;
    }
}