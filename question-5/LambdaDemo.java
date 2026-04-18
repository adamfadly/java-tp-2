package question5;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;

/**
 * Demonstrasi Lambda Expression dan Functional Programming di Java.
 *
 * Lambda = fungsi anonim (tanpa nama, tanpa class).
 * Format: (parameter) -> { body }
 * Menyederhanakan kode dengan menghilangkan boilerplate anonymous class.
 */
public class LambdaDemo {

    record Product(String name, String category, double price, int stock) {}

    public static void demonstrate() {
        System.out.println("  >>> Lambda & Functional Programming:\n");

        List<Product> products = Arrays.asList(
            new Product("Laptop ASUS", "Elektronik", 12_000_000, 15),
            new Product("Mouse Logitech", "Elektronik", 350_000, 50),
            new Product("Buku Java", "Pendidikan", 150_000, 100),
            new Product("Headset Sony", "Elektronik", 800_000, 30),
            new Product("Meja Kerja", "Furnitur", 1_500_000, 8),
            new Product("Kursi Gaming", "Furnitur", 2_200_000, 5)
        );

        // 1. Lambda dengan Comparator — sort tanpa anonymous class
        System.out.println("  [1] Sort berdasarkan harga (lambda Comparator):");
        products.stream()
            .sorted((a, b) -> Double.compare(a.price(), b.price()))
            .forEach(p -> System.out.printf("      Rp%,.0f - %s%n", p.price(), p.name()));

        System.out.println();

        // 2. Stream + Lambda — filter & map
        System.out.println("  [2] Filter Elektronik harga > Rp500.000:");
        List<String> filtered = products.stream()
            .filter(p -> p.category().equals("Elektronik"))
            .filter(p -> p.price() > 500_000)
            .map(Product::name)
            .collect(Collectors.toList());
        filtered.forEach(name -> System.out.println("      - " + name));

        System.out.println();

        // 3. Functional interface: Function, Predicate, Consumer
        System.out.println("  [3] Functional Interface:");

        Function<Double, Double> applyDiscount = price -> price * 0.9;
        Predicate<Product> isElektronik = p -> p.category().equals("Elektronik");
        Consumer<Product> printProduct = p ->
            System.out.printf("      %s | Harga diskon: Rp%,.0f%n",
                p.name(), applyDiscount.apply(p.price()));

        products.stream()
            .filter(isElektronik)
            .forEach(printProduct);

        System.out.println();

        // 4. Method reference
        System.out.println("  [4] Method Reference (::):");
        products.stream()
            .map(Product::name)
            .forEach(System.out::println);

        System.out.println();

        // 5. Reduce — total nilai inventory
        System.out.println("  [5] Total nilai inventory (reduce):");
        double totalValue = products.stream()
            .mapToDouble(p -> p.price() * p.stock())
            .sum();
        System.out.printf("      Total: Rp%,.0f%n", totalValue);
    }
}
