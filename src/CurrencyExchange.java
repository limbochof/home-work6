import java.util.ArrayList;
import java.util.List;

public class CurrencyExchange implements ISubject {
    private List<IObserver> observers = new ArrayList<>();
    private String currency = "USD/KZT";
    private double rate;

    public void setRate(double rate) {
        this.rate = rate;
        notifyObservers();
    }

    @Override
    public void registerObserver(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (IObserver observer : observers) {
            observer.update(currency, rate);
        }
    }
}