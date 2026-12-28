public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = new Vehicle[4];
        vehicles[0] = new Trotro("GE-4021-24", 15, 4.0, "Legon - Tema");
        vehicles[1] = new Taxi("GR-7788-23", 12.0, true);
        vehicles[2] = new IntercityBus("GT-5510-22", 50, 45.0, "OA Travel");
        vehicles[3] = new VipBus("GN-9901-25", 32, 60.0, "VIP Express", true);

        for (int i = 0; i < vehicles.length; i++) {
            Vehicle v = vehicles[i];
            System.out.println(v.getDetails() + " | Fare: " + v.calculateFare(20));
        }
    }
}