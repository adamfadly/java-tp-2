package question4;

/**
 * Simulasi rekening bank — mendemonstrasikan exception handling
 * dalam sistem keuangan nyata.
 */
public class BankAccount {
    private String accountNumber;
    private String owner;
    private double balance;

    public BankAccount(String accountNumber, String owner, double initialBalance) {
        this.accountNumber = accountNumber;
        this.owner = owner;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getOwner() { return owner; }
    public double getBalance() { return balance; }

    /**
     * Deposit — validasi input dengan exception.
     */
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Jumlah deposit harus lebih dari 0. Input: " + amount);
        }
        balance += amount;
        System.out.printf("  [DEPOSIT] Rp%.0f berhasil. Saldo: Rp%.0f%n", amount, balance);
    }

    /**
     * Withdraw — melempar checked exception jika saldo tidak cukup.
     * Pemanggil WAJIB menangani InsufficientFundsException.
     */
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Jumlah penarikan harus lebih dari 0.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(amount, balance);
        }
        balance -= amount;
        System.out.printf("  [TARIK] Rp%.0f berhasil. Saldo: Rp%.0f%n", amount, balance);
    }

    /**
     * Transfer ke rekening lain.
     */
    public void transfer(BankAccount target, double amount) throws InsufficientFundsException {
        System.out.printf("  [TRANSFER] Rp%.0f dari %s ke %s...%n",
                amount, this.owner, target.owner);
        this.withdraw(amount);
        target.deposit(amount);
        System.out.println("  Transfer berhasil.");
    }
}
