package question3;

/**
 * PartTimeEmployee — karyawan paruh waktu, gaji dihitung per jam.
 */
public class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hoursWorked;

    public PartTimeEmployee(String id, String name, String dept,
                            int years, double hourlyRate, int hoursWorked) {
        super(id, name, dept, years);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public void setHoursWorked(int hours) {
        if (hours < 0) {
            System.out.println("  [ERROR] Jam kerja tidak boleh negatif.");
            return;
        }
        this.hoursWorked = hours;
    }

    @Override
    public double calculateSalary() {
        double base = hourlyRate * hoursWorked;
        return base + getSeniorityBonus();
    }

    @Override
    public String getRole() {
        return "Karyawan Kontrak (Part-Time)";
    }

    @Override
    public String generateReport() {
        return String.format(
            "  [LAPORAN] %s | %s | %d jam x Rp%.0f = Rp%.0f | Total: Rp%.0f",
            getName(), getRole(), hoursWorked, hourlyRate,
            hourlyRate * hoursWorked, calculateSalary()
        );
    }
}
