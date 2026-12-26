public class VehicleTest {
    /*
     * STUDENT NAME : HARUNA MOHAMMED
     * STUDENT ID    : 22440040
     * Q2 INHERITANCE
     *
     *
     * */

    public static void main(String[] args) {
        Vehicle[] vehicles = {
                new Taxi("GT-1234-20", 5.00, true),
                new Trotro("GT-5678-20", 18, 2.00, "Circle - Madina"),
                new IntercityBus("AS-2468-20", 45, 10.00, "Roadline"),
                new VIPBus("AS-1357-20", 30, 20.00, "Express", true)
        };

        double tripDistanceKm = 20;
        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for %.0f km: %.2f%n", tripDistanceKm,
                    vehicle.calculateFare(tripDistanceKm));
            System.out.println();
        }
    }
}
