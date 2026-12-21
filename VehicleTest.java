// Name: ANEFO NASH
// Student ID: 22480962
// Question 2: Inheritance (Transport Fares) - test program

public class VehicleTest {

    public static void main(String[] args) {
        // One of each type, all stored as the parent type Vehicle.
        Vehicle[] vehicles = {
            new Vehicle("GR-0001-24", 10, 5.00),
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GR-5678-24", 10.00, true),
            new Taxi("GR-5679-24", 10.00, false),
            new IntercityBus("AS-2020-24", 60, 50.00, "OA Travel"),
            new VipBus("AS-3030-24", 45, 50.00, "VIP Jeoun", true)
        };

        double km = 20;
        System.out.println("Fares for a " + km + " km trip");
        System.out.println("------------------------------");

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare: GHS %.2f%n%n", v.calculateFare(km));
        }
    }
}