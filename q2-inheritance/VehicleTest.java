// NAME: AGYEKUM MICHEAL SHEM
// STUDENT ID: 22459785
// QUESTION:2
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Trotro("GR-1234-24", 15, 5.00, "Madina - Legon"),
                new Taxi("GT-5678-25", 10.00, true),
                new IntercityBus("GW-2468-24", 50, 25.00, "Intercity STC"),
                new VipBus("GV-1357-25", 30, 40.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("20 km fare: GHS %.2f%n%n", vehicle.calculateFare(20));
        }
    }
}
