
// Name: Griffith Nana Baffour Berko
// Student ID: 22437503
// Question 2: Inheritance

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 5.0, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.0, true),
            new IntercityBus("AS-4321-22", 45, 20.0, "STC"),
            new VipBus("GW-8765-24", 30, 20.0, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}