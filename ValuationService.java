// Interface for valuation
import java.util.List;

public interface ValuationService {
    double calculateAverageBuyPrice(List<Trade> trades);
    double calculatePNL(List<Trade> trades, double currentPrice);
}
