package question1;

/**
 * Kelas dasar Vehicle menggunakan encapsulation (private fields + getter/setter)
 * Semua atribut disembunyikan dan hanya bisa diakses melalui method publik.
 */
public class Vehicle {
    private String brand;
    private String model;
    private int year;
    private double fuelLevel; // 0.0 - 100.0

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.fuelLevel = 100.0;
    }

    // Getter & Setter — encapsulation: kontrol akses data
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getYear() { return year; }

    public double getFuelLevel() { return fuelLevel; }
    public void setFuelLevel(double fuelLevel) {
        if (fuelLevel < 0 || fuelLevel > 100) {
            System.out.println("  [ERROR] Fuel level tidak valid: " + fuelLevel);
            return;
        }
        this.fuelLevel = fuelLevel;
    }

    public void refuel(double amount) {
        double newLevel = this.fuelLevel + amount;
        setFuelLevel(Math.min(newLevel, 100.0));
        System.out.println("  Mengisi bahan bakar. Level sekarang: " + this.fuelLevel + "%");
    }

    public void displayInfo() {
        System.out.println("  Kendaraan : " + brand + " " + model + " (" + year + ")");
        System.out.println("  Bahan Bakar: " + fuelLevel + "%");
    }

    // Method yang bisa di-override oleh subclass (polimorfisme)
    public String getVehicleType() {
        return "Kendaraan Umum";
    }
}
