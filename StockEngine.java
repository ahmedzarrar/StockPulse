public class StockEngine implements Runnable {
    @Override
    public void run() {
        try {
            while (true) {
                StockGenerator.updatePrices();
                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            System.out.println("Stock engine stopped.");
        }
    }
}