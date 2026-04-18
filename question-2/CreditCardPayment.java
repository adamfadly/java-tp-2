package question2;

/**
 * Pembayaran kartu kredit — override processPayment() dengan logika
 * verifikasi limit kartu kredit.
 */
public class CreditCardPayment implements Payment {
    private String cardNumber;
    private double creditLimit;
    private double usedCredit;

    public CreditCardPayment(String cardNumber, double creditLimit) {
        this.cardNumber = cardNumber;
        this.creditLimit = creditLimit;
        this.usedCredit = 0;
    }

    private String getMaskedCard() {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }

    @Override
    public boolean validatePayment(double amount) {
        return (creditLimit - usedCredit) >= amount;
    }

    @Override
    public void processPayment(double amount) {
        if (!validatePayment(amount)) {
            System.out.println("  [GAGAL] Limit kartu tidak mencukupi.");
            System.out.println("  Sisa limit: Rp" + (creditLimit - usedCredit));
            return;
        }
        usedCredit += amount;
        System.out.println("  [SUKSES] Pembayaran kartu kredit Rp" + amount + " berhasil.");
        System.out.println("  Kartu: " + getMaskedCard() + " | Sisa limit: Rp" + (creditLimit - usedCredit));
    }

    @Override
    public String getPaymentMethod() {
        return "Kartu Kredit";
    }
}
