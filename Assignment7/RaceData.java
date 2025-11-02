package Assignment7;

class RaceData {
    private final String driverName;
    private final int position;
    private final double speed;

    public RaceData(String driverName, int position, double speed) {
        this.driverName = driverName;
        this.position = position;
        this.speed = speed;
    }

    public String getDriverName() {
        return driverName;
    }

    public int getPosition() {
        return position;
    }

    public double getSpeed() {
        return speed;
    }
}