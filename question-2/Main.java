package question2;

/**
 * ============================================================
 * PERTANYAAN 2: Polymorphism — Ride-Hailing Payment System
 * ============================================================
 *
 * a) Polymorphism = satu method/interface berperilaku berbeda tergantung objek.
 *    - Compile-time (overloading): method sama, parameter berbeda.
 *    - Runtime (overriding): method sama, implementasi berbeda di subclass.
 *
 * b) Calculator -> overloading | Payment -> overriding
 *
 * c) Sistem ride-hailing menggunakan interface Payment sehingga kode
 *    pemrosesan transaksi tidak perlu tahu jenis pembayaran apa yang dipakai.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  DEMO POLYMORPHISM — RIDE-HAILING");
        System.out.println("========================================\n");

        // --- Compile-time Polymorphism: Method Overloading ---
        System.out.println(">>> [1] Method Overloading — Kalkulator Tarif:");
        Calculator calc = new Calculator();
        double jarak = 10.0;

        System.out.println("  Jarak tempuh: " + jarak + " km");
        System.out.printf("  Tarif biasa         : Rp%.0f%n", calc.calculate(jarak));
        System.out.printf("  Tarif surge (x1.5)  : Rp%.0f%n", calc.calculate(jarak, 1.5));
        System.out.printf("  Tarif + diskon 10%%  : Rp%.0f%n", calc.calculate(jarak, 1.5, 10));

        System.out.println();

        // --- Runtime Polymorphism: Method Overriding via Interface ---
        System.out.println(">>> [2] Method Overriding — Sistem Pembayaran:");

        // Semua bertipe Payment (runtime polymorphism)
        Payment[] payments = {
            new CashPayment(50000),
            new CreditCardPayment("1234567890123456", 500000),
            new EWalletPayment("GoPay", "08123456789", 30000)
        };

        double tarifPerjalanan = calc.calculate(jarak, 1.5, 10);

        for (Payment payment : payments) {
            System.out.println("\n  -- Metode: " + payment.getPaymentMethod() + " --");
            payment.processPayment(tarifPerjalanan);
        }

        System.out.println("\n========================================");
        System.out.println("  Polymorphism: kode 'payment.processPayment()'");
        System.out.println("  yang sama memanggil logika berbeda di");
        System.out.println("  CashPayment, CreditCard, dan EWallet.");
        System.out.println("========================================");
    }
}
