// Name: Richmond Odumanye
// Student ID: 22474236
// Question: Q2: Inheritance
public class VehicleTest {

    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Vehicle("GR-1111-24", 20, 10.0),
                new Trotro("GR-1234-24", 15, 3.0, "Circle - Madina"),
                new Taxi("GW-4321-24", 5.0, true),
                new IntercityBus("GT-8821-24", 45, 15.0, "STC"),
                new VipBus("GE-9901-24", 30, 20.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;
        for (Vehicle v : fleet) {
            System.out.printf("%s | Fare (%.0f km): GHS %.2f%n",
                    v.getDetails(), distanceKm, v.calculateFare(distanceKm));
        }
    }
}