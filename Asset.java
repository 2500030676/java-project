// Abstract base class
public abstract class Asset {
    protected String symbol;

    public Asset(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public abstract double getCurrentPrice();
}