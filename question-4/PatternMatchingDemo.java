package question4;

/**
 * Demonstrasi Pattern Matching dengan instanceof (Java 16+).
 *
 * Sebelum pattern matching: harus cast manual setelah instanceof check.
 * Setelah pattern matching: variabel bertipe langsung tersedia — lebih aman & ringkas.
 */
public class PatternMatchingDemo {

    // Hierarki kelas shape untuk demo
    static abstract class Shape {
        abstract String name();
    }
    static class Circle extends Shape {
        double radius;
        Circle(double r) { this.radius = r; }
        @Override String name() { return "Lingkaran"; }
    }
    static class Rectangle extends Shape {
        double width, height;
        Rectangle(double w, double h) { this.width = w; this.height = h; }
        @Override String name() { return "Persegi Panjang"; }
    }
    static class Triangle extends Shape {
        double base, height;
        Triangle(double b, double h) { this.base = b; this.height = h; }
        @Override String name() { return "Segitiga"; }
    }

    /**
     * Tanpa pattern matching (Java lama — verbose & rawan ClassCastException).
     */
    public static double calculateAreaOldStyle(Object shape) {
        if (shape instanceof Circle) {
            Circle c = (Circle) shape; // cast manual
            return Math.PI * c.radius * c.radius;
        } else if (shape instanceof Rectangle) {
            Rectangle r = (Rectangle) shape;
            return r.width * r.height;
        } else if (shape instanceof Triangle) {
            Triangle t = (Triangle) shape;
            return 0.5 * t.base * t.height;
        }
        return 0;
    }

    /**
     * Dengan pattern matching instanceof (Java 16+) — lebih aman & ringkas.
     * Variabel langsung ter-cast dan ter-scope dengan benar.
     */
    public static double calculateAreaModern(Object shape) {
        if (shape instanceof Circle c) {
            return Math.PI * c.radius * c.radius;
        } else if (shape instanceof Rectangle r) {
            return r.width * r.height;
        } else if (shape instanceof Triangle t) {
            return 0.5 * t.base * t.height;
        }
        return 0;
    }

    public static void demonstratePatternMatching() {
        Shape[] shapes = {
            new Circle(7),
            new Rectangle(5, 8),
            new Triangle(6, 9)
        };

        System.out.println("  >>> Pattern Matching instanceof (Java 16+):");
        for (Shape s : shapes) {
            double area = calculateAreaModern(s);
            System.out.printf("  %s -> Luas: %.2f%n", s.name(), area);
        }

        System.out.println("\n  Keunggulan pattern matching:");
        System.out.println("  - Tidak perlu cast manual (menghindari ClassCastException)");
        System.out.println("  - Variabel hanya ada dalam scope yang tepat");
        System.out.println("  - Kode lebih ringkas dan mudah dibaca");
    }
}
