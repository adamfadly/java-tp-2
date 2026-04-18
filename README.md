# Java TP-2 — OOP & Fitur Modern Java

Tugas Pemrograman Java yang mencakup konsep OOP inti dan fitur modern Java (17+).

## Prasyarat

- **Java 17+** (wajib untuk sealed class & pattern matching)
- Tidak memerlukan Maven/Gradle — kompilasi manual dengan `javac`

Cek versi Java:
```bash
java -version
```

---

## Struktur Project

```
java-tp-2/
├── run.sh               ← Script utama untuk menjalankan tiap pertanyaan
├── README.md
├── build/               ← Output kompilasi (dibuat otomatis)
│
├── question-1/          ← Inheritance & Encapsulation
│   ├── Vehicle.java     ← Superclass dengan encapsulation
│   ├── Car.java         ← Subclass mewarisi Vehicle
│   ├── Motorbike.java   ← Subclass mewarisi Vehicle
│   └── Main.java        ← Entry point & demonstrasi
│
├── question-2/          ← Polymorphism
│   ├── Payment.java     ← Interface (kontrak runtime polymorphism)
│   ├── CashPayment.java
│   ├── CreditCardPayment.java
│   ├── EWalletPayment.java
│   ├── Calculator.java  ← Method overloading (compile-time polymorphism)
│   └── Main.java
│
├── question-3/          ← Abstract Class & Interface
│   ├── Employee.java    ← Abstract class
│   ├── FullTimeEmployee.java
│   ├── PartTimeEmployee.java
│   ├── Payable.java     ← Interface
│   ├── Reportable.java  ← Interface
│   └── Main.java
│
├── question-4/          ← Exception Handling & Pattern Matching
│   ├── BankAccount.java
│   ├── InsufficientFundsException.java
│   ├── PatternMatchingDemo.java
│   └── Main.java
│
└── question-5/          ← Lambda, Sealed Class, Final Class
    ├── LambdaDemo.java
    ├── SealedClassDemo.java
    ├── FinalClassDemo.java
    └── Main.java
```

---

## Cara Menjalankan

### Menggunakan Script (Direkomendasikan)

```bash
# Beri izin eksekusi (hanya perlu sekali)
chmod +x run.sh

# Jalankan per pertanyaan
./run.sh 1    # Pertanyaan 1
./run.sh 2    # Pertanyaan 2
./run.sh 3    # Pertanyaan 3
./run.sh 4    # Pertanyaan 4
./run.sh 5    # Pertanyaan 5

# Jalankan semua sekaligus
./run.sh all

# Bersihkan build
./run.sh clean
```

### Kompilasi & Jalankan Manual

```bash
# Buat folder build
mkdir -p build

# Kompilasi (contoh question-1)
javac -d build question-1/*.java

# Jalankan
java -cp build question1.Main
```

---

## Dokumentasi Tiap Pertanyaan

---

### Pertanyaan 1 — Inheritance & Encapsulation

**Topik:** Pewarisan dan Enkapsulasi

**Konsep yang Didemonstrasikan:**

| Konsep | Implementasi |
|--------|-------------|
| Inheritance | `Car extends Vehicle`, `Motorbike extends Vehicle` |
| Encapsulation | Field `private`, akses via getter/setter dengan validasi |
| Code Reusability | `brand`, `model`, `year`, `refuel()` cukup ditulis sekali di `Vehicle` |

**Poin Penting:**
- **Inheritance** memungkinkan `Car` dan `Motorbike` menggunakan kode `Vehicle` tanpa menulis ulang
- **Encapsulation** melindungi `fuelLevel` dari nilai tidak valid (setter mevalidasi 0–100)
- Perbedaan: Inheritance = *hierarki kelas*, Encapsulation = *penyembunyian data*

```bash
./run.sh 1
```

---

### Pertanyaan 2 — Polymorphism

**Topik:** Polimorfisme Compile-time & Runtime

**Konsep yang Didemonstrasikan:**

| Tipe Polimorfisme | Implementasi |
|-------------------|-------------|
| Compile-time (Overloading) | `Calculator.calculate()` dengan 1, 2, atau 3 parameter |
| Runtime (Overriding) | `Payment.processPayment()` berbeda di `CashPayment`, `CreditCardPayment`, `EWalletPayment` |

**Skenario Bisnis:** Sistem pembayaran ride-hailing (Grab/Gojek) — kode yang sama `payment.processPayment(amount)` bisa menangani tunai, kartu kredit, atau e-wallet.

```bash
./run.sh 2
```

---

### Pertanyaan 3 — Abstract Class & Interface

**Topik:** Kelas Abstrak dan Antarmuka

**Perbandingan Abstract Class vs Interface:**

| Aspek | Abstract Class (`Employee`) | Interface (`Payable`, `Reportable`) |
|-------|----------------------------|--------------------------------------|
| Field/State | Bisa punya field | Tidak bisa punya field instance |
| Constructor | Ada | Tidak ada |
| Pewarisan | Single inheritance | Multiple implementation |
| Penggunaan | IS-A (Employee *adalah* entitas) | CAN-DO (Employee *bisa* dihitung gajinya) |

**Mengapa Netflix/Amazon memakai Interface:**
- **Loose coupling**: komponen tidak bergantung implementasi konkret
- **Testability**: mudah di-mock saat unit test
- **Scalability**: tambah implementasi baru tanpa mengubah kode lama (Open/Closed Principle)

```bash
./run.sh 3
```

---

### Pertanyaan 4 — Exception Handling & Pattern Matching

**Topik:** Penanganan Eksepsi dan Pattern Matching

**Konsep yang Didemonstrasikan:**

| Konsep | Implementasi |
|--------|-------------|
| Custom Exception | `InsufficientFundsException extends Exception` |
| try-catch-finally | Transaksi bank + validasi input |
| Multi-catch | `NumberFormatException`, `IllegalArgumentException`, `NullPointerException` |
| Pattern Matching | `instanceof Circle c` (Java 16+) — tanpa cast manual |

**Mengapa penting di sistem keuangan:**
- Transaksi yang gagal tidak boleh mengorbankan konsistensi data
- `finally` menjamin log/cleanup selalu berjalan
- Custom exception memberikan konteks error yang bermakna bisnis

```bash
./run.sh 4
```

---

### Pertanyaan 5 — Lambda, Sealed Class & Final Class

**Topik:** Fitur Modern Java

**Lambda Expression:**
- Mengganti anonymous class dengan sintaks ringkas `(param) -> ekspresi`
- Digunakan bersama Stream API: `filter()`, `map()`, `sorted()`, `reduce()`
- Functional interface: `Function<T,R>`, `Predicate<T>`, `Consumer<T>`

**Sealed Class (Java 17+):**
- Membatasi subclass yang diizinkan dengan `permits`
- Berpasangan dengan `switch` expression — compiler memastikan semua kasus tertangani (exhaustive)
- Lebih ekspresif dari enum (tiap variant bisa punya field berbeda)

**Final Class:**
- Tidak bisa diwariskan — mencegah subclass mengubah perilaku kritis
- Contoh di JDK: `String`, `Integer`, `LocalDate`, `UUID`
- Berguna untuk keamanan (token, hash) dan immutability

```bash
./run.sh 5
```

---

## Ringkasan Konsep

```
OOP Fundamentals
├── Inheritance     → Reuse kode lewat hierarki kelas
├── Encapsulation   → Sembunyikan data, kontrol akses
├── Polymorphism    → Satu interface, banyak perilaku
├── Abstract Class  → Template dengan state bersama
└── Interface       → Kontrak kemampuan (loose coupling)

Modern Java
├── Exception Handling → Robustness & error recovery
├── Pattern Matching   → Type-safe branching (Java 16+)
├── Lambda & Stream    → Functional programming ringkas
├── Sealed Class       → Hierarki terkontrol (Java 17+)
└── Final Class        → Immutability & keamanan
```
