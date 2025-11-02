package Assignment7;

class LiveBroadcast implements RaceObserver {
    @Override
    public void update(RaceData data) {
        System.out.println("LiveBroadcast Update: " + data.getDriverName() +
                " now at position " + data.getPosition() +
                " with speed " + data.getSpeed() + " km/h");
    }
}
