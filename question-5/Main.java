package question5;

/**
 * ============================================================
 * PERTANYAAN 5: Lambda, Sealed Class, Final Class
 * ============================================================
 *
 * a) Lambda = fungsi anonim yang menyederhanakan ekspresi fungsional.
 *    Format: (param) -> ekspresi. Digunakan dengan Stream API, Comparator,
 *    functional interface. Menghilangkan boilerplate anonymous class.
 *
 * b) Sealed class membatasi hierarki pewarisan ke set yang diketahui compiler.
 *    Berpasangan dengan pattern matching untuk exhaustive switch.
 *    Lebih ekspresif dari enum (tiap variant bisa punya field berbeda).
 *
 * c) final class: tidak bisa diwariskan. Digunakan untuk keamanan (String,
 *    Integer, AuthToken) dan immutability. JVM bisa optimasi lebih agresif.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  DEMO LAMBDA, SEALED CLASS & FINAL CLASS");
        System.out.println("========================================\n");

        // --- Lambda Expression ---
        System.out.println(">>> [1] LAMBDA EXPRESSION & STREAM API:");
        System.out.println("    (Sistem Inventori E-Commerce)\n");
        LambdaDemo.demonstrate();

        System.out.println("----------------------------------------\n");

        // --- Sealed Class ---
        System.out.println(">>> [2] SEALED CLASS:");
        System.out.println("    (Sistem Status Order)\n");
        SealedClassDemo.demonstrate();

        System.out.println("----------------------------------------\n");

        // --- Final Class ---
        System.out.println(">>> [3] FINAL CLASS:");
        System.out.println("    (AuthToken & Keamanan)\n");
        FinalClassDemo.demonstrate();

        System.out.println("\n========================================");
        System.out.println("  Lambda: kode fungsional ringkas.");
        System.out.println("  Sealed: hierarki terkontrol + switch exhaustive.");
        System.out.println("  Final: immutability + keamanan dari subclass.");
        System.out.println("========================================");
    }
}
