package question1;

/**
 * Motorbike mewarisi Vehicle — mendapatkan semua fitur Vehicle.
 * Menambahkan properti unik: jenis (sport/matic/bebek) dan kapasitas mesin (cc).
 */
public class Motorbike extends Vehicle {
    private String bikeType; // sport, matic, bebek
    private int engineCC;

    public Motorbike(String brand, String model, int year, String bikeType, int engineCC) {
        super(brand, model, year);
        this.bikeType = bikeType;
        this.engineCC = engineCC;
    }

    public String getBikeType() { return bikeType; }
    public int getEngineCC() { return engineCC; }

    @Override
    public String getVehicleType() {
        return "Motor";
    }

    @Override
    public void displayInfo() {
        System.out.println("  [" + getVehicleType() + "]");
        super.displayInfo();
        System.out.println("  Jenis Motor     : " + bikeType);
        System.out.println("  Kapasitas Mesin : " + engineCC + " cc");
    }

    public void wheelie() {
        System.out.println("  " + getBrand() + " " + getModel() + " melakukan wheelie!");
    }
}
