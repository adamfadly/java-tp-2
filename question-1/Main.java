package question1;

/**
 * ============================================================
 * PERTANYAAN 1: Inheritance & Encapsulation
 * ============================================================
 *
 * a) Inheritance memungkinkan subclass mewarisi properti dan method dari
 *    superclass, menghindari duplikasi kode (code reusability).
 *
 * b) Vehicle -> Car dan Vehicle -> Motorbike.
 *
 * c) Encapsulation menyembunyikan data internal (private fields) dan
 *    mengontrol akses lewat getter/setter — berbeda dengan inheritance
 *    yang berfokus pada hierarki kelas. Encapsulation penting untuk
 *    keamanan data bisnis: validasi data masuk, mencegah modifikasi
 *    langsung yang tidak sah.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  DEMO INHERITANCE & ENCAPSULATION");
        System.out.println("========================================\n");

        // --- Membuat objek Car (mewarisi Vehicle) ---
        Car car = new Car("Toyota", "Avanza", 2023, 4, 7);

        System.out.println(">>> Informasi Mobil:");
        car.displayInfo();
        car.honk();

        System.out.println();

        // --- Membuat objek Motorbike (mewarisi Vehicle) ---
        Motorbike moto = new Motorbike("Honda", "CBR 150R", 2022, "Sport", 150);

        System.out.println(">>> Informasi Motor:");
        moto.displayInfo();
        moto.wheelie();

        System.out.println();

        // --- Demonstrasi Encapsulation: validasi setter ---
        System.out.println(">>> Demo Encapsulation (validasi fuel level):");
        car.setFuelLevel(-10);   // nilai tidak valid, ditolak
        car.setFuelLevel(50);    // valid
        car.refuel(80);          // melebihi 100%, dicap otomatis ke 100%
        System.out.println("  Fuel level akhir: " + car.getFuelLevel() + "%");

        System.out.println();

        // --- Polimorfisme ringan: Vehicle reference ---
        System.out.println(">>> Polimorfisme (Vehicle reference):");
        Vehicle[] vehicles = { car, moto };
        for (Vehicle v : vehicles) {
            System.out.println("  Tipe: " + v.getVehicleType()
                    + " | Brand: " + v.getBrand() + " " + v.getModel());
        }

        System.out.println("\n========================================");
        System.out.println("  Inheritance: Car & Motorbike mewarisi");
        System.out.println("  semua atribut & method dari Vehicle.");
        System.out.println("  Encapsulation: field private, akses");
        System.out.println("  dikontrol getter/setter + validasi.");
        System.out.println("========================================");
    }
}
