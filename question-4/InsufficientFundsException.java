package question4;

/**
 * Custom checked exception untuk transaksi keuangan.
 * Custom exception memberikan pesan error yang spesifik dan bermakna bisnis.
 */
public class InsufficientFundsException extends Exception {
    private double requiredAmount;
    private double availableAmount;

    public InsufficientFundsException(double required, double available) {
        super(String.format("Dana tidak cukup. Dibutuhkan: Rp%.0f, Tersedia: Rp%.0f",
                required, available));
        this.requiredAmount = required;
        this.availableAmount = available;
    }

    public double getRequiredAmount() { return requiredAmount; }
    public double getAvailableAmount() { return availableAmount; }
    public double getShortfall() { return requiredAmount - availableAmount; }
}
