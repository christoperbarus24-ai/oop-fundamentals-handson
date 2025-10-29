import java.util.regex.Pattern;

public class AccessModifiersPractice {
    public static void main(String[] args) {
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");

        // Latihan 1: Tunjukkan masalah dengan public instance variables
        BadExample bad = new BadExample("Fajril", 16, 5_000_000, "fajril@email.com");
        System.out.println("\nData awal:");
        bad.displayInfo();

        // Tunjukkan bagaimana data bisa dirusak dari luar
        System.out.println("\n*** DEMONSTRASI DATA CORRUPTION ***");
        bad.age = -50; // Umur negatif - tidak masuk akal!
        bad.salary = -1_000_000; // Gaji negatif!
        bad.email = "bukan-email"; // Email tidak valid!
        bad.name = ""; // Nama kosong!

        System.out.println("\nData setelah corruption:");
        bad.displayInfo();
        System.out.println("\nMASALAH: Data bisa dirusak tanpa validasi!");

        // ===== ENCAPSULATION SOLUTION =====
        System.out.println("\n=== ENCAPSULATION SOLUTION ===");

        // Latihan 2: Implementasi encapsulation
        GoodExample good = new GoodExample("Kenzo", 25, 3_500_000, "kenzo@email.com");
        System.out.println("\nData awal:");
        good.displayInfo();

        // Coba ubah data dengan validasi
        System.out.println("\n*** MENCOBA UBAH DATA ***");
        good.setAge(-50); // Akan ditolak
        good.setSalary(-1_000_000); // Akan ditolak
        good.setEmail("bukan-email"); // Akan ditolak
        good.setName(""); // Akan ditolak

        System.out.println("\nMencoba dengan data valid:");
        good.setAge(35);
        good.setSalary(8_500_000);
        good.setEmail("kenzo,star@email.com");

        System.out.println("\nData setelah update valid:");
        good.displayInfo();

        System.out.println("\nSOLUSI: Data terlindungi dengan encapsulation!");

        // Business methods
        System.out.println("\nBusiness Logic:");
        System.out.println("Usia pensiun? " + good.isRetirementAge());
        System.out.println("Pajak: Rp " + good.calculateTax());

        // ===== ACCESS MODIFIER COMBINATIONS =====
        System.out.println("\n=== ACCESS MODIFIER COMBINATIONS ===");

        AccessModifierDemo demo = new AccessModifierDemo();

        System.out.println("\nAkses dari main method (class berbeda, package sama):");
        System.out.println("Public field:  " + demo.publicField);
        System.out.println("Protected field:  " + demo.protectedField);
        System.out.println("Default field:   " + demo.defaultField);
        // System.out.println("Private field:  " + demo.privateField); //  Error - tidak bisa diakses

        System.out.println("\nMemanggil methods:");
        demo.publicMethod();
        demo.protectedMethod();
        demo.defaultMethod();
        // demo.privateMethod(); //  Error - tidak bisa dipanggil

        System.out.println("\nTest akses dari dalam class:");
        demo.testAccess(); // Dari dalam class, semua bisa diakses

        // ===== GETTER/SETTER BEST PRACTICES =====
        System.out.println("\n=== GETTER/SETTER BEST PRACTICES ===");

        BankAccountSecure account = new BankAccountSecure("BCC12345", 5_000_000, "1234");

        System.out.println("\nInformasi Account:");
        System.out.println("Nomor: " + account.getAccountNumber()); // Read-only
        System.out.println("Status: " + account.getAccountStatus());

        System.out.println("\n*** DEPOSIT ***");
        account.deposit(2_500_000);

        System.out.println("\n*** WITHDRAW dengan PIN salah ***");
        account.withdraw(1_500_000, "9999");

        System.out.println("\n*** WITHDRAW dengan PIN benar ***");
        account.withdraw(8000_000, "1234");

        System.out.println("\n*** GANTI PIN ***");
        account.changePin("1234", "6789");

        System.out.println("\n*** CEK BALANCE ***");
        account.checkBalance("6789");

        System.out.println("\n*** SECURITY LEVEL (Write-only) ***");
        account.setSecurityLevel(3);
    }
}

// ===== CLASS DEFINITIONS =====

// 1. BadExample (dengan public variables)
class BadExample {
    // Semua variables public - tunjukkan masalahnya
    public String name;
    public int age;
    public double salary;
    public String email;

    // Constructor sederhana
    public BadExample(String name, int age, double salary, String email) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.email = email;
    }

    // Method untuk menunjukkan data
    public void displayInfo() {
        System.out.println("Nama: "  + name);
        System.out.println("Umur: "  + age);
        System.out.println("Gaji: Rp " + salary);
        System.out.println("Email: " + email);
    }
}

// 2. GoodExample (dengan encapsulation)
class GoodExample {
    // Private instance variables
    private String name;
    private int age;
    private double salary;
    private String email;

    // Constructor dengan parameter validation
    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    // Getter methods
    public String getName()   { return name; }
    public int    getAge()    { return age; }
    public double getSalary() { return salary; }
    public String getEmail()  { return email; }

    // Setter methods dengan validation
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("ERROR: Nama tidak boleh kosong!");
            return;
        }
        this.name = name;
        System.out.println("Nama berhasil diubah: " + name);
    }

    public void setAge(int age) {
        if (age < 17 || age > 65) {
            System.out.println("ERROR: Umur harus antara 17-65 tahun!");
            return;
        }
        this.age = age;
        System.out.println("Umur berhasil diubah: " + age);
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            System.out.println("ERROR: Gaji harus positif!");
            return;
        }
        this.salary = salary;
        System.out.println("Gaji berhasil diubah: Rp " + salary);
    }

    public void setEmail(String email) {
        if (!validateEmail(email)) {
            System.out.println("ERROR: Format email tidak valid!");
            return;
        }
        this.email = email;
        System.out.println("Email berhasil diubah: " + email);
    }

    // Business methods
    private boolean validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        return Pattern.matches(emailRegex, email);
    }

    public boolean isRetirementAge() {
        return age >= 60;
    }

    public double calculateTax() {
        if (salary < 5_000_000) {
            return salary * 0.05;      // 5%
        } else if (salary < 10_000_000) {
            return salary * 0.15;      // 15%
        } else {
            return salary * 0.25;      // 25%
        }
    }

    public void displayInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Umur: " + age);
        System.out.println("Gaji: Rp " + salary);
        System.out.println("Email: " + email);
    }
}

// 3. BankAccountSecure
class BankAccountSecure {
    // Private variables
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked;
    private int failedAttempts;
    private int securityLevel;   // Write-only property

    // Constructor dengan validation
    public BankAccountSecure(String accountNumber, double balance, String pin) {
        if (accountNumber == null || accountNumber.length() < 5) {
            throw new IllegalArgumentException("Nomor account tidak valid!");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Saldo awal tidak boleh negatif!");
        }
        if (pin == null || pin.length() != 4 || !pin.matches("\\d{4}")) {
            throw new IllegalArgumentException("PIN harus 4 digit angka!");
        }

        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
        this.isLocked = false;
        this.failedAttempts = 0;
        this.securityLevel = 1;
    }

    // Public interface methods
    public void deposit(double amount) {
        if (isLocked) {
            System.out.println("Account terkunci! Hubungi customer service.");
            return;
        }
        if (!isValidAmount(amount)) {
            System.out.println("Jumlah deposit tidak valid!");
            return;
        }
        balance += amount;
        System.out.println("Deposit berhasil: Rp " + amount);
        System.out.println("Saldo baru: Rp " + balance);
    }

    public void withdraw(double amount, String pin) {
        if (isLocked) {
            System.out.println("Account terkunci! Hubungi customer service.");
            return;
        }
        if (!validatePin(pin)) {
            return;  // validatePin sudah print error message
        }
        if (!isValidAmount(amount)) {
            System.out.println("Jumlah penarikan tidak valid!");
            return;
        }
        if (amount > balance) {
            System.out.println("Saldo tidak cukup!");
            return;
        }
        balance -= amount;
        failedAttempts = 0; // reset setelah berhasil
        System.out.println("Penarikan berhasil: Rp " + amount);
        System.out.println("Saldo baru: Rp " + balance);
    }

    public void checkBalance(String pin) {
        if (isLocked) {
            System.out.println("Account terkunci! Hubungi customer service.");
            return;
        }
        if (!validatePin(pin)) {
            return;
        }
        failedAttempts = 0;
        System.out.println("Saldo account " + accountNumber + ": Rp " + balance);
    }

    public void changePin(String oldPin, String newPin) {
        if (isLocked) {
            System.out.println("Account terkunci! Hubungi customer service.");
            return;
        }
        if (!validatePin(oldPin)) {
            return;
        }
        if (newPin == null || newPin.length() != 4 || !newPin.matches("\\d{4}")) {
            System.out.println("PIN baru harus 4 digit angka!");
            return;
        }
        pin = newPin;
        failedAttempts = 0;
        System.out.println("PIN berhasil diubah!");
    }

    // Private helper methods
    private boolean validatePin(String inputPin) {
        if (inputPin == null || !inputPin.equals(pin)) {
            failedAttempts++;
            System.out.println("PIN salah! Percobaan ke-" + failedAttempts);
            if (failedAttempts >= 3) {
                lockAccount();
            }
            return false;
        }
        return true;
    }

    private void lockAccount() {
        isLocked = true;
        System.out.println("ACCOUNT TERKUNCI setelah 3× kesalahan PIN!");
    }

    private boolean isValidAmount(double amount) {
        return amount > 0 && amount <= 100_000_000; // Max 100 juta per transaksi
    }

    // Read-only properties (getter tanpa setter)
    public String getAccountNumber() {
        return accountNumber;
    }
    public String getAccountStatus() {
        return isLocked ? "LOCKED" : "ACTIVE";
    }

    // Write-only property (setter tanpa getter)
    public void setSecurityLevel(int level) {
        if (level < 1 || level > 5) {
            System.out.println("Security level harus antara 1-5");
            return;
        }
        securityLevel = level;
        System.out.println("Security level diubah ke: " + level);
    }
}

// 4. AccessModifierDemo
class AccessModifierDemo {
    private String privateField   = "Private";
    protected String protectedField = "Protected";
    String defaultField            = "Default";  // package-private
    public String publicField       = "Public";

    private void privateMethod() {
        System.out.println("Private method called");
    }
    protected void protectedMethod() {
        System.out.println("Protected method called");
    }
    void defaultMethod() {
        System.out.println("Default method called");
    }
    public void publicMethod() {
        System.out.println("Public method called");
    }

    public void testAccess() {
        System.out.println("--- Akses dari dalam class ---");
        System.out.println("Private field:   " + privateField);
        System.out.println("Protected field: " + protectedField);
        System.out.println("Default field:   " + defaultField);
        System.out.println("Public field:    " + publicField);

        privateMethod();
        protectedMethod();
        defaultMethod();
        publicMethod();

        System.out.println("Semua members bisa diakses dari dalam class sendiri!");
    }
}