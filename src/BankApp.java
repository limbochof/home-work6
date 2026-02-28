public class BankApp implements IObserver {
    @Override
    public void update(String currency, double rate) {
        System.out.println("Банк: " + currency + " is " + rate);
    }
}