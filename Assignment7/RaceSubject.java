package Assignment7;
interface RaceSubject {
    void attach(RaceObserver observer);
    void detach(RaceObserver observer);
    void notifyObservers();
}
