import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

public class StockGenerator {

    private static final Random random = new Random();
    private static final Map<String, Double> stockPrices = new ConcurrentHashMap<>();

    static {
        stockPrices.put("AAPL", 150.0);
        stockPrices.put("TSLA", 700.0);
        stockPrices.put("GOOG", 2700.0);
    }

    // Only StockEngine will call this
    public static void updatePrices() {
        for (String stock : stockPrices.keySet()) {
            double currentPrice = stockPrices.get(stock);
            double change = (random.nextDouble() * 10) - 5;
            double newPrice = Math.round((currentPrice + change) * 100.0) / 100.0;
            stockPrices.put(stock, newPrice);
        }
    }

    // Everyone else reads from here
    public static Map<String, Double> getPrices() {
        return stockPrices;
    }
}