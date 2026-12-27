// Name: Nelson Amoako Yeboah | Student ID: 22442004 | Question: Q2

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
            new Taxi("GW-4510-23", 10.0, true),
            new IntercityBus("GT-8821-24", 45, 25.0, "STC"),
            new VipBus("GE-9901-25", 32, 30.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for %.0f km: GHS %.2f%n%n", distanceKm, v.calculateFare(distanceKm));
        }
    }
}