package question3;

/**
 * Interface Reportable — kontrak pelaporan kinerja karyawan.
 * Satu kelas bisa mengimplementasikan banyak interface (tidak bisa multi-inherit kelas).
 */
public interface Reportable {
    String generateReport();
    void printReport();
}
