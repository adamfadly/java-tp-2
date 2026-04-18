package question2;

/**
 * Pembayaran tunai — mengimplementasikan interface Payment.
 * Method overriding: processPayment() didefinisikan ulang sesuai logika tunai.
 */
public class CashPayment implements Payment {
    private double cashInHand;

    public CashPayment(double cashInHand) {
        this.cashInHand = cashInHand;
    }

    @Override
    public boolean validatePayment(double amount) {
        return cashInHand >= amount;
    }

    @Override
    public void processPayment(double amount) {
        if (!validatePayment(amount)) {
            System.out.println("  [GAGAL] Uang tunai tidak cukup. Dimiliki: Rp"
                    + cashInHand + ", Dibutuhkan: Rp" + amount);
            return;
        }
        cashInHand -= amount;
        System.out.println("  [SUKSES] Pembayaran tunai Rp" + amount + " berhasil.");
        System.out.println("  Kembalian: Rp" + (cashInHand));
    }

    @Override
    public String getPaymentMethod() {
        return "Tunai (Cash)";
    }
}
