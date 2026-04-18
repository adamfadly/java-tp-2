package question2;

/**
 * Contoh Compile-time Polymorphism (Method Overloading).
 * Nama method sama (calculate) tapi parameter berbeda.
 */
public class Calculator {

    // Overload 1: hitung ongkos berdasarkan jarak saja (tarif flat)
    public double calculate(double distanceKm) {
        double baseFare = 5000;
        double perKm = 2000;
        return baseFare + (distanceKm * perKm);
    }

    // Overload 2: hitung ongkos dengan multiplier (surge pricing)
    public double calculate(double distanceKm, double surgeMultiplier) {
        return calculate(distanceKm) * surgeMultiplier;
    }

    // Overload 3: hitung ongkos + biaya layanan + diskon
    public double calculate(double distanceKm, double surgeMultiplier, double discountPercent) {
        double fare = calculate(distanceKm, surgeMultiplier);
        double serviceFee = 1000;
        double discount = fare * (discountPercent / 100);
        return fare + serviceFee - discount;
    }
}
