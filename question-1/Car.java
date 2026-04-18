package question1;

/**
 * Car mewarisi (extends) Vehicle — mendapatkan semua atribut dan method Vehicle.
 * Menambahkan properti unik: jumlah pintu dan kapasitas penumpang.
 * Ini adalah contoh code reusability melalui inheritance.
 */
public class Car extends Vehicle {
    private int numberOfDoors;
    private int passengerCapacity;

    public Car(String brand, String model, int year, int numberOfDoors, int passengerCapacity) {
        super(brand, model, year); // memanggil constructor kelas induk
        this.numberOfDoors = numberOfDoors;
        this.passengerCapacity = passengerCapacity;
    }

    public int getNumberOfDoors() { return numberOfDoors; }
    public int getPassengerCapacity() { return passengerCapacity; }

    @Override
    public String getVehicleType() {
        return "Mobil";
    }

    @Override
    public void displayInfo() {
        System.out.println("  [" + getVehicleType() + "]");
        super.displayInfo(); // memanggil method induk
        System.out.println("  Jumlah Pintu    : " + numberOfDoors);
        System.out.println("  Kapasitas       : " + passengerCapacity + " orang");
    }

    public void honk() {
        System.out.println("  " + getBrand() + " " + getModel() + ": Beep Beep!");
    }
}
