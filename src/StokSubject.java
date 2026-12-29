
import java.util.ArrayList;

public class StokSubject {
    private static StokSubject instance;
    private ArrayList<StokObserver> observers = new ArrayList<>();

    private StokSubject() {}

    public static StokSubject getInstance() {
        if (instance == null) {
            instance = new StokSubject();
        }
        return instance;
    }

    public void addObserver(StokObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(StokObserver observer) {
        observers.remove(observer);
    }

    public void bildirimGonder(String mesaj) {
        for (StokObserver o : observers) {
            o.stokGuncellendi(mesaj);
        }
    }
}