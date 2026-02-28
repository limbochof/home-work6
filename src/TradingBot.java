public class TradingBot implements IObserver {
    @Override
    public void update(String currency, double rate) {
        if (rate > 500) {
            System.out.println("TradingBot: Selling " + currency);
        }
    }
}