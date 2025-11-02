package Assignment7;

import java.util.ArrayList;
import java.util.List;

class Race implements RaceSubject {
    private final List<RaceObserver> observers = new ArrayList<>();
    private RaceData currentData;

    @Override
    public void attach(RaceObserver observer) {
        observers.add(observer);
    }

    @Override
    public void detach(RaceObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (RaceObserver observer : observers) {
            observer.update(currentData);
        }
    }

    public void updateRaceData(String driver, int position, double speed) {
        this.currentData = new RaceData(driver, position, speed);
        notifyObservers();
    }
}
