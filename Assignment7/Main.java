package Assignment7;

public class Main {
    public static void main(String[] args) {
        Race race = new Race();

        RaceObserver pitCrew = new PitCrewDisplay();
        RaceObserver broadcast = new LiveBroadcast();
        RaceObserver analytics = new RaceAnalytics();

        race.attach(pitCrew);
        race.attach(broadcast);
        race.attach(analytics);

        race.updateRaceData("Max Verstappen", 1, 310.5);
        race.updateRaceData("Lewis Hamilton", 2, 299.0);

        race.detach(analytics);
        race.updateRaceData("Charles Leclerc", 3, 305.2);
    }
}
