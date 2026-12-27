// Name: PAOLO BUABENG ARHIN
// Student ID: 22460593
// Question 2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Vehicle("GR-1234-24", 15, 5.00),
            new Trotro("GT-2345-23", 15, 3.00, "Madina to Circle"),
            new Taxi("GW-3456-22", 10.00, true),
            new Taxi("GE-4567-21", 10.00, false),
            new IntercityBus("AS-5678-24", 45, 20.00, "STC"),
            new VipBus("GN-6789-25", 30, 20.00, "VIP Jeoun", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getClass().getSimpleName() + ": " + v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}
