// Name: ANEFO NASH
// Student ID: 22480962
// Question 2: Inheritance (Transport Fares)

public class IntercityBus extends Vehicle {

    private String company;

    public IntercityBus(String registrationNumber, int capacity, double baseFare, String company) {
        super(registrationNumber, capacity, baseFare);
        this.company = company;
    }

    public String getCompany() {
        return company;
    }

    // calculateFare() is NOT overridden: an intercity bus uses the Vehicle fare.

    @Override
    public String getDetails() {
        return super.getDetails() + " | Company: " + company;
    }
}