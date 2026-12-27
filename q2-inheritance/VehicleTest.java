// Name: NANCY OYEDI TEYE | Student ID: 22480154 | Question 2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-2000-26", 18, 3.00, "Madina to Legon"),
            new Taxi("GR-3000-26", 8.00, true),
            new IntercityBus("GR-4000-26", 45, 20.00, "City Express"),
            new VipBus("GR-5000-26", 30, 30.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n%n", vehicle.calculateFare(20));
        }
    }
}
