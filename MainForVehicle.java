public class MainForVehicle
{
    static final String FORMAT =
            "%-15s %-15s %-12s %-10s %-12s %-15s %-8s %-10s\n";

    static final String ROW_FORMAT =
            "%-15s %-15s %-12.2f %-10s %-12s %-15s %-8s %-10.2f\n";

    public static void main(String[] args)
    {
        Vehicle defV = new Vehicle();
        Vehicle v2 = new Vehicle("Rolls Royce", "Phantom", 67000000, "RP69420");
        Vehicle v3 = new Vehicle(v2);
        v3.setMfgCode("RP6769420");

        // Different mileage values for each vehicle
        double mileage1 = defV.calcTripMileage(120, 6, "Petrol");
        double mileage2 = v2.calcTripMileage(200, 8, "Diesel");
        double mileage3 = v3.calcTripMileage(300, 10, "Electric");

        printTableHeader();

        printVehicleRow(defV, mileage1);
        printVehicleRow(v2, mileage2);
        printVehicleRow(v3, mileage3);

        System.out.println("\n================ DRIVING SIMULATION ================\n");

        simulateVehicle(defV, mileage1);
        simulateVehicle(v2, mileage2);
        simulateVehicle(v3, mileage3);
    }

    public static void printTableHeader()
    {
        System.out.printf(FORMAT,
                "Brand", "Model", "Price", "Color",
                "MfgCode", "RegNo", "Year", "Mileage");

        System.out.println("------------------------------------------------------------------------------------------------------");
    }

    public static void printVehicleRow(Vehicle v, double mileage)
    {
        System.out.printf(ROW_FORMAT,
                v.brandName,
                v.modelName,
                v.price,
                v.color,
                v.getMfgCode(),
                v.getRegNo(),
                v.mfgYear,
                mileage);
    }

    public static void simulateVehicle(Vehicle v, double mileage)
    {
        System.out.println("Vehicle: " + v.brandName + " " + v.modelName);

        v.start(30);
        v.drive(1, 30, 100);

        System.out.println("Mileage: " + mileage);

        v.stop();
        System.out.println();
    }
}
