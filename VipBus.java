// Name: ANEFO NASH
// Student ID: 22480962
// Question 2: Inheritance (Transport Fares)

public class VipBus extends IntercityBus {

    private boolean hasWifi;

    public VipBus(String registrationNumber, int capacity, double baseFare,
                  String company, boolean hasWifi) {
        super(registrationNumber, capacity, baseFare, company);
        this.hasWifi = hasWifi;
    }

    public boolean hasWifi() {
        return hasWifi;
    }

    @Override
    public double calculateFare(double km) {
        // super here is IntercityBus, which uses the Vehicle fare.
        return 1.5 * super.calculateFare(km);
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Wi-Fi: " + (hasWifi ? "Yes" : "No");
    }
}