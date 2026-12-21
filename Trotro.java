// Name: ANEFO NASH
// Student ID: 22480962
// Question 2: Inheritance (Transport Fares)

public class Trotro extends Vehicle {

    private String route;

    public Trotro(String registrationNumber, int capacity, double baseFare, String route) {
        super(registrationNumber, capacity, baseFare);
        this.route = route;
    }

    public String getRoute() {
        return route;
    }

    @Override
    public double calculateFare(double km) {
        return baseFare + 0.80 * km;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + " | Route: " + route;
    }
}