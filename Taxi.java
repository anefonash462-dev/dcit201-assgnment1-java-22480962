// Name: ANEFO NASH
// Student ID: 22480962
// Question 2: Inheritance (Transport Fares)

public class Taxi extends Vehicle {

    private boolean airConditioned;

    // A taxi always has 4 seats, so capacity is not a parameter.
    public Taxi(String reg, double baseFare, boolean airConditioned) {
        super(reg, 4, baseFare);
        this.airConditioned = airConditioned;
    }

    public boolean isAirConditioned() {
        return airConditioned;
    }

    @Override
    public double calculateFare(double km) {
        double fare = super.calculateFare(km); // the normal Vehicle fare
        if (airConditioned) {
            fare = fare * 1.20; // 20% more for A/C
        }
        return fare;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | A/C: " + (airConditioned ? "Yes" : "No");
    }
}