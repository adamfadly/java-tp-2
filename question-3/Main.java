package question3;

/**
 * ============================================================
 * PERTANYAAN 3: Abstract Class vs Interface — HR System
 * ============================================================
 *
 * a) Abstract Class: memiliki state (field), constructor, method konkret+abstrak.
 *    Interface: hanya kontrak method; kelas bisa implements banyak interface.
 *    Gunakan abstract class untuk IS-A (Employee IS-A thing),
 *    interface untuk CAN-DO (Employee CAN calculate salary).
 *
 * b) Employee (abstract) -> FullTimeEmployee & PartTimeEmployee.
 *
 * c) Netflix/Amazon bergantung interface untuk:
 *    - Loose coupling: komponen tidak bergantung implementasi konkret.
 *    - Testability: mudah di-mock saat unit test.
 *    - Scalability: tambah implementasi baru tanpa ubah kode lama (Open/Closed Principle).
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  DEMO ABSTRACT CLASS & INTERFACE");
        System.out.println("  Sistem HR Perusahaan");
        System.out.println("========================================\n");

        // Membuat karyawan tetap
        FullTimeEmployee ft1 = new FullTimeEmployee(
            "FT-001", "Budi Santoso", "Engineering",
            5, 8_000_000, 500_000, 300_000
        );

        FullTimeEmployee ft2 = new FullTimeEmployee(
            "FT-002", "Sari Dewi", "Marketing",
            3, 7_000_000, 500_000, 300_000
        );

        // Membuat karyawan part-time
        PartTimeEmployee pt1 = new PartTimeEmployee(
            "PT-001", "Andi Pratama", "Design",
            1, 75_000, 120
        );

        PartTimeEmployee pt2 = new PartTimeEmployee(
            "PT-002", "Lina Kusuma", "Support",
            2, 65_000, 100
        );

        System.out.println(">>> Slip Gaji Karyawan:\n");

        // Polimorfisme: referensi Employee untuk semua tipe
        Employee[] employees = { ft1, ft2, pt1, pt2 };
        for (Employee emp : employees) {
            emp.generatePayslip();
            System.out.println();
        }

        System.out.println(">>> Laporan Kinerja (via interface Reportable):\n");
        for (Employee emp : employees) {
            emp.printReport();
        }

        System.out.println("\n>>> Penggunaan interface Payable langsung:");
        Payable payable = ft1; // upcasting ke interface
        System.out.printf("  Gaji Budi via Payable: Rp%.0f%n", payable.calculateSalary());

        System.out.println("\n========================================");
        System.out.println("  Abstract Class: Employee mendefinisikan");
        System.out.println("  state & perilaku bersama + method abstrak.");
        System.out.println("  Interface: Payable & Reportable sebagai");
        System.out.println("  kontrak kemampuan (loose coupling).");
        System.out.println("========================================");
    }
}
