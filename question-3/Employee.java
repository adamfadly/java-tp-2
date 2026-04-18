package question3;

/**
 * Abstract class Employee — mendefinisikan atribut umum semua karyawan.
 *
 * Perbedaan abstract class vs interface:
 * - Abstract class: bisa punya field, constructor, method konkret + abstrak.
 *   Digunakan saat ada state/perilaku yang dibagi antar subclass (IS-A).
 * - Interface: hanya kontrak (method abstrak + default method).
 *   Digunakan untuk mendefinisikan kemampuan yang bisa dimiliki berbagai kelas (CAN-DO).
 *
 * Subclass WAJIB mengimplementasikan method abstract calculateSalary() dan getRole().
 */
public abstract class Employee implements Payable, Reportable {
    private String employeeId;
    private String name;
    private String department;
    private int yearsOfService;

    public Employee(String employeeId, String name, String department, int yearsOfService) {
        this.employeeId = employeeId;
        this.name = name;
        this.department = department;
        this.yearsOfService = yearsOfService;
    }

    // Getter
    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public int getYearsOfService() { return yearsOfService; }

    // Method abstrak — setiap subclass WAJIB mengimplementasikan ini
    public abstract double calculateSalary();
    public abstract String getRole();

    // Method konkret — sudah ada implementasi, subclass boleh override
    public double getSeniorityBonus() {
        return yearsOfService * 500_000;
    }

    @Override
    public void generatePayslip() {
        System.out.println("  --------- SLIP GAJI ---------");
        System.out.println("  ID       : " + employeeId);
        System.out.println("  Nama     : " + name);
        System.out.println("  Jabatan  : " + getRole());
        System.out.println("  Divisi   : " + department);
        System.out.printf("  Bonus Senioritas: Rp%.0f%n", getSeniorityBonus());
        System.out.printf("  TOTAL GAJI      : Rp%.0f%n", calculateSalary());
        System.out.println("  -----------------------------");
    }

    @Override
    public void printReport() {
        System.out.println(generateReport());
    }
}
