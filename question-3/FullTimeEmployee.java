package question3;

/**
 * FullTimeEmployee — karyawan tetap dengan gaji pokok bulanan + tunjangan.
 * Extends Employee: mewarisi semua properti + mengimplementasikan method abstrak.
 */
public class FullTimeEmployee extends Employee {
    private double baseSalary;
    private double healthAllowance;
    private double transportAllowance;

    public FullTimeEmployee(String id, String name, String dept,
                            int years, double baseSalary,
                            double healthAllowance, double transportAllowance) {
        super(id, name, dept, years);
        this.baseSalary = baseSalary;
        this.healthAllowance = healthAllowance;
        this.transportAllowance = transportAllowance;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + healthAllowance + transportAllowance + getSeniorityBonus();
    }

    @Override
    public String getRole() {
        return "Karyawan Tetap (Full-Time)";
    }

    @Override
    public String generateReport() {
        return String.format(
            "  [LAPORAN] %s | %s | Gaji Pokok: Rp%.0f | Total: Rp%.0f | Masa Kerja: %d tahun",
            getName(), getRole(), baseSalary, calculateSalary(), getYearsOfService()
        );
    }
}
