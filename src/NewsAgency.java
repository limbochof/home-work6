public class NewsAgency implements IObserver {
    @Override
    public void update(String currency, double rate) {
        System.out.println("Жаналык: " + currency + " мөлшерлемесі өзгерді " + rate);
    }
}