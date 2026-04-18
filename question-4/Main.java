package question4;

import java.util.Scanner;

/**
 * ============================================================
 * PERTANYAAN 4: Exception Handling & Pattern Matching
 * ============================================================
 *
 * a) Exception handling mencegah crash aplikasi dan memastikan transaksi
 *    keuangan aman. Dalam sistem e-commerce/keuangan, setiap error harus
 *    ditangani dengan pesan yang jelas dan state yang konsisten.
 *
 * b) try-catch-finally: try = kode berisiko, catch = tangani error,
 *    finally = selalu dijalankan (cleanup resource).
 *
 * c) Pattern matching instanceof menghilangkan kebutuhan cast manual,
 *    mencegah ClassCastException, dan mempersempit scope variabel.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  DEMO EXCEPTION HANDLING & PATTERN MATCHING");
        System.out.println("========================================\n");

        // --- Demo 1: try-catch-finally dengan rekening bank ---
        System.out.println(">>> [1] Try-Catch-Finally — Transaksi Bank:\n");

        BankAccount alice = new BankAccount("BCA-001", "Alice", 1_000_000);
        BankAccount bob   = new BankAccount("BCA-002", "Bob",   250_000);

        System.out.println("  Saldo awal Alice: Rp1.000.000 | Bob: Rp250.000\n");

        // Skenario 1: Transfer berhasil
        System.out.println("  [Skenario 1] Transfer Rp200.000 dari Alice ke Bob:");
        try {
            alice.transfer(bob, 200_000);
        } catch (InsufficientFundsException e) {
            System.out.println("  [CATCH] " + e.getMessage());
        } finally {
            System.out.printf("  [FINALLY] Saldo Alice: Rp%.0f | Bob: Rp%.0f%n",
                    alice.getBalance(), bob.getBalance());
        }

        System.out.println();

        // Skenario 2: Transfer gagal (saldo tidak cukup)
        System.out.println("  [Skenario 2] Transfer Rp2.000.000 dari Bob ke Alice (gagal):");
        try {
            bob.transfer(alice, 2_000_000);
        } catch (InsufficientFundsException e) {
            System.out.println("  [CATCH InsufficientFundsException] " + e.getMessage());
            System.out.printf("  Kekurangan dana: Rp%.0f%n", e.getShortfall());
        } finally {
            System.out.printf("  [FINALLY] Saldo Alice: Rp%.0f | Bob: Rp%.0f%n",
                    alice.getBalance(), bob.getBalance());
        }

        System.out.println();

        // Skenario 3: Input tidak valid — IllegalArgumentException
        System.out.println("  [Skenario 3] Deposit jumlah negatif (input tidak valid):");
        try {
            alice.deposit(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("  [CATCH IllegalArgumentException] " + e.getMessage());
        } catch (Exception e) {
            // Catch-all sebagai fallback
            System.out.println("  [CATCH Exception] Unexpected: " + e.getMessage());
        } finally {
            System.out.println("  [FINALLY] Blok ini selalu dieksekusi (cleanup/logging).");
        }

        System.out.println();

        // --- Demo 2: Validasi input dari user dengan try-catch ---
        System.out.println(">>> [2] Try-Catch — Validasi Input Pengguna:\n");
        demonstrateInputValidation();

        System.out.println();

        // --- Demo 3: Pattern Matching ---
        System.out.println(">>> [3] Pattern Matching instanceof:");
        System.out.println();
        PatternMatchingDemo.demonstratePatternMatching();

        System.out.println("\n========================================");
        System.out.println("  Exception handling: aplikasi tetap");
        System.out.println("  berjalan dan state tetap konsisten");
        System.out.println("  meski terjadi error input/logika.");
        System.out.println("========================================");
    }

    private static void demonstrateInputValidation() {
        String[] userInputs = { "500000", "abc", "-100", "750000", null };

        for (String input : userInputs) {
            System.out.println("  Input: \"" + input + "\"");
            try {
                if (input == null) {
                    throw new NullPointerException("Input tidak boleh null.");
                }
                double amount = Double.parseDouble(input); // bisa lempar NumberFormatException
                if (amount <= 0) {
                    throw new IllegalArgumentException("Jumlah harus positif.");
                }
                System.out.printf("  -> Jumlah valid: Rp%.0f%n", amount);
            } catch (NumberFormatException e) {
                System.out.println("  -> [ERROR] Bukan angka: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("  -> [ERROR] Nilai tidak valid: " + e.getMessage());
            } catch (NullPointerException e) {
                System.out.println("  -> [ERROR] " + e.getMessage());
            } finally {
                System.out.println("  -> [FINALLY] Validasi selesai untuk input ini.\n");
            }
        }
    }
}
