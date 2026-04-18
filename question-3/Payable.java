package question3;

/**
 * Interface Payable — kontrak perhitungan gaji.
 * Interface hanya mendefinisikan KONTRAK (what), bukan implementasi (how).
 * Dapat diimplementasikan oleh banyak kelas berbeda (multiple interface).
 */
public interface Payable {
    double calculateSalary();
    void generatePayslip();
}
