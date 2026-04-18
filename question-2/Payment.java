package question2;

/**
 * Interface Payment — kontrak yang harus dipenuhi semua jenis pembayaran.
 * Runtime polymorphism: setiap subclass mengimplementasikan processPayment()
 * dengan cara yang berbeda-beda.
 */
public interface Payment {
    void processPayment(double amount);
    String getPaymentMethod();
    boolean validatePayment(double amount);
}
