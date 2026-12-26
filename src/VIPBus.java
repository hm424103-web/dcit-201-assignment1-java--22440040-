/*
 * STUDENT NAME : HARUNA MOHAMMED
 * STUDENT ID    : 22440040
 * Q2 INHERITANCE
 *
 *
 * */


public class VIPBus extends IntercityBus {
    private final boolean hasWifi;

    public VIPBus(String registrationNumber, int capacity, double baseFare, String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        return super.calculateFare(km) * 1.5;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | wifi " + (hasWifi ? "yes" : "no");
    }
}
