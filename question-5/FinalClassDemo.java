package question5;

/**
 * Demonstrasi Final Class.
 *
 * final class tidak bisa di-extend (diwariskan).
 * Digunakan ketika:
 * - Keamanan: mencegah subclass mengganti perilaku kritis (misal: String, Integer).
 * - Immutability: objek tidak bisa dimodifikasi setelah dibuat.
 * - Performance: JVM bisa melakukan optimasi (inlining) karena tahu tidak ada subclass.
 *
 * Contoh di JDK: String, Integer, Long, Boolean, LocalDate, UUID.
 */
public final class FinalClassDemo {

    // --- Contoh: Immutable Token untuk Autentikasi ---
    // final class: tidak bisa diwariskan, tidak bisa perilakunya diubah subclass.
    public static final class AuthToken {
        private final String token;
        private final String userId;
        private final long expiresAt;

        public AuthToken(String userId, long validDurationMs) {
            this.userId = userId;
            this.token = generateToken(userId);
            this.expiresAt = System.currentTimeMillis() + validDurationMs;
        }

        private String generateToken(String userId) {
            // Simulasi hash sederhana (produksi gunakan JWT/HMAC)
            return "TKN-" + userId.hashCode() + "-" + System.currentTimeMillis();
        }

        public boolean isValid() {
            return System.currentTimeMillis() < expiresAt;
        }

        public String getToken() { return token; }
        public String getUserId() { return userId; }
        public long getExpiresAt() { return expiresAt; }

        @Override
        public String toString() {
            return String.format("AuthToken{user='%s', valid=%b, token='%s'}",
                    userId, isValid(), token.substring(0, Math.min(20, token.length())) + "...");
        }
    }

    // --- Contoh: final method dalam kelas biasa ---
    static class BaseProcessor {
        // final method: subclass tidak boleh override ini
        public final void logTransaction(String message) {
            System.out.println("  [LOG " + System.currentTimeMillis() + "] " + message);
        }

        public void process(String data) {
            System.out.println("  Memproses: " + data);
        }
    }

    static class SecureProcessor extends BaseProcessor {
        @Override
        public void process(String data) {
            // Boleh override method biasa
            String sanitized = data.replaceAll("[<>\"']", ""); // basic XSS prevention
            super.process(sanitized);
        }
        // logTransaction() TIDAK bisa di-override — terlindungi
    }

    public static void demonstrate() {
        System.out.println("  >>> Final Class — AuthToken & Final Method:\n");

        // Final class: AuthToken tidak bisa di-extend
        AuthToken token = new AuthToken("user-123", 3600_000);
        System.out.println("  Token dibuat: " + token);
        System.out.println("  Token valid: " + token.isValid());

        System.out.println();

        // Final method dalam inheritance
        SecureProcessor proc = new SecureProcessor();
        proc.process("<script>alert('xss')</script>Hello World");
        proc.logTransaction("Transaksi diproses oleh SecureProcessor");

        System.out.println();
        System.out.println("  Mengapa final class penting:");
        System.out.println("  - String final: tidak bisa disubclass yang mengubah equals()/hashCode()");
        System.out.println("  - AuthToken final: subclass jahat tidak bisa override isValid()");
        System.out.println("  - JVM mengoptimasi virtual method call pada final class");
    }
}
