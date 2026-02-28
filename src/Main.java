public class Main {
    public static void main(String[] args) {
        PaymentContext payment = new PaymentContext();
        payment.setStrategy(new CreditCardPayment());
        payment.executePayment(1000);

        CurrencyExchange exchange = new CurrencyExchange();
        exchange.registerObserver(new BankApp());
        exchange.registerObserver(new TradingBot());
        exchange.registerObserver(new NewsAgency());

        exchange.setRate(510.0);
    }
}