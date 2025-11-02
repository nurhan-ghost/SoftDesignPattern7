package Assignment7;

class PitCrewDisplay implements RaceObserver {
    @Override
    public void update(RaceData data) {
        System.out.println("PitCrew Driver: " + data.getDriverName() +
                " | Position: " + data.getPosition() +
                " | Speed: " + data.getSpeed() + " km/h");
    }
}

