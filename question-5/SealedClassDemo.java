package question5;

/**
 * Demonstrasi Sealed Class (Java 17+).
 *
 * Sealed class membatasi kelas mana saja yang boleh menjadi subclass-nya.
 * Keunggulan vs pewarisan tradisional:
 * - Exhaustiveness: compiler tahu semua subclass yang mungkin.
 * - Keamanan desain: mencegah subclass liar dari luar paket.
 * - Berpasangan baik dengan pattern matching (switch expression).
 */
public class SealedClassDemo {

    // Sealed class — hanya OrderStatus berikut yang boleh extend Shape
    sealed interface OrderStatus permits
        SealedClassDemo.Pending,
        SealedClassDemo.Processing,
        SealedClassDemo.Shipped,
        SealedClassDemo.Delivered,
        SealedClassDemo.Cancelled {}

    // Setiap subclass harus pilih: final, sealed, atau non-sealed
    record Pending(String orderId) implements OrderStatus {}
    record Processing(String orderId, String warehouseId) implements OrderStatus {}
    record Shipped(String orderId, String trackingNumber) implements OrderStatus {}
    record Delivered(String orderId, String receivedBy) implements OrderStatus {}
    record Cancelled(String orderId, String reason) implements OrderStatus {}

    /**
     * Switch expression dengan pattern matching — exhaustive (tidak perlu default).
     * Compiler memastikan semua kasus tertangani.
     */
    public static String describeStatus(OrderStatus status) {
        return switch (status) {
            case Pending p       -> "Order " + p.orderId() + " menunggu konfirmasi.";
            case Processing p    -> "Order " + p.orderId() + " diproses di gudang " + p.warehouseId() + ".";
            case Shipped p       -> "Order " + p.orderId() + " dikirim. No. resi: " + p.trackingNumber() + ".";
            case Delivered p     -> "Order " + p.orderId() + " diterima oleh " + p.receivedBy() + ".";
            case Cancelled p     -> "Order " + p.orderId() + " dibatalkan. Alasan: " + p.reason() + ".";
        };
    }

    public static void demonstrate() {
        System.out.println("  >>> Sealed Class — Sistem Status Order E-Commerce:\n");

        OrderStatus[] orders = {
            new Pending("ORD-001"),
            new Processing("ORD-002", "GDG-JAKARTA"),
            new Shipped("ORD-003", "JNE-789456123"),
            new Delivered("ORD-004", "Budi Santoso"),
            new Cancelled("ORD-005", "Stok habis")
        };

        for (OrderStatus s : orders) {
            System.out.println("  " + describeStatus(s));
        }

        System.out.println();
        System.out.println("  Keunggulan Sealed Class:");
        System.out.println("  - Compiler menjamin switch exhaustive (tidak perlu default case)");
        System.out.println("  - Mencegah subclass baru dari luar modul");
        System.out.println("  - Lebih aman dari enum (bisa membawa data berbeda tiap variant)");
    }
}
