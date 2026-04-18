package question2;

/**
 * Pembayaran e-wallet — override processPayment() dengan logika saldo digital.
 */
public class EWalletPayment implements Payment {
    private String walletName;
    private String phoneNumber;
    private double balance;

    public EWalletPayment(String walletName, String phoneNumber, double balance) {
        this.walletName = walletName;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    public void topUp(double amount) {
        balance += amount;
        System.out.println("  Top-up " + walletName + " Rp" + amount
                + " berhasil. Saldo: Rp" + balance);
    }

    @Override
    public boolean validatePayment(double amount) {
        return balance >= amount;
    }

    @Override
    public void processPayment(double amount) {
        if (!validatePayment(amount)) {
            System.out.println("  [GAGAL] Saldo " + walletName + " tidak cukup. Saldo: Rp" + balance);
            return;
        }
        balance -= amount;
        System.out.println("  [SUKSES] Pembayaran " + walletName + " Rp" + amount + " berhasil.");
        System.out.println("  No: " + phoneNumber + " | Sisa saldo: Rp" + balance);
    }

    @Override
    public String getPaymentMethod() {
        return "E-Wallet (" + walletName + ")";
    }
}
