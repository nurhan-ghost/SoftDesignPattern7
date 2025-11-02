package Assignment7;

class RaceAnalytics implements RaceObserver {
    @Override
    public void update(RaceData data) {
        if (data.getSpeed() > 300) {
            System.out.println("Analytics " + data.getDriverName() +
                    " reached top speed: " + data.getSpeed());
        }
    }
}
