// Concrete subclass of Asset
public class Crypto extends Asset {
    private double currentPrice;

    public Crypto(String symbol, double currentPrice) {
        super(symbol);
        this.currentPrice = currentPrice;
    }

    @Override
    public double getCurrentPrice() {
        return currentPrice;
    }

    public void setCurrentPrice(double price) {
        this.currentPrice = price;
    }
}