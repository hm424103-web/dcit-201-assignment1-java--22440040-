Name : Haruna Mohammed
ID: 22440040

public class MoMoWallet {
    /*

        STUDENT NAME: HARUNA MOHAMMED
        STUDENT ID:     22440040
        QUESTION # : Q1
         */
         MoMoWallet.java
    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 500.00;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (ownerName == null || ownerName.trim().isEmpty()) {
            throw new IllegalArgumentException("Owner name is required.");
        }
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException("Phone number must be 10 digits and start with 0.");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must contain exactly 4 digits.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }


    public boolean deposit(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) return false;
        balance += amount;
        transactionCount++;
        return true;
    }


    public boolean withdraw(double amount, String enteredPin) {
        if (!isValidPinForWallet(enteredPin) || !Double.isFinite(amount) || amount <= 0) return false;
        if (amount > balance || withdrawnToday + amount > DAILY_LIMIT) return false;
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }


    public boolean transfer(MoMoWallet to, double amount, String enteredPin) {
        if (to == null || to == this) return false;
        if (!withdraw(amount, enteredPin)) return false;
        // The same amount validation is used by withdraw(), so this deposit succeeds.
        to.deposit(amount);
        return true;
    }


    public boolean changePin(String oldPin, String newPin) {
        if (!isValidPinForWallet(oldPin) || !isValidPin(newPin)) return false;
        pin = newPin;
        return true;
    }


    public void resetDailyWithdrawals() {
        withdrawnToday = 0.0;
    }

    public String getOwnerName() { return ownerName; }
    public String getPhonenumber() { return phoneNumber; }
    public double getBalance() { return balance; }
    public int getTransactionCount() { return transactionCount; }


    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "*****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return String.format("%s (%s):GHS %.2f", ownerName, getMaskedPhone(), balance);
    }

    private boolean isValidPinForWallet(String candidate) {
        return pin.equals(candidate);
    }

    private static boolean isValidPin(String candidate) {
        return candidate != null && candidate.matches("[0-9]{4}");
    }
}
WalletTest.java
public class WalletTest {
    /*
        STUDENT NAME: HARUNA MOHAMMED
        STUDENT ID:     22440040
        QUESTION # : Q1
    */






    public static void main(String[] args) {
        MoMoWallet amaWallet = new MoMoWallet("Ama", "0241234567", "1234");
        MoMoWallet kojoWallet = new MoMoWallet("Kojo", "0559876543", "5678");

        System.out.println("Valid deposit: " + amaWallet.deposit(1000.00));
        System.out.println("Invalid deposit (negative amount): " + amaWallet.deposit(-50.00));

        System.out.println("Withdrawal with wrong PIN: " + amaWallet.withdraw(50.00, "9999"));
        System.out.println("Successful withdrawal: " + amaWallet.withdraw(50.00, "1234"));

        System.out.println("Transfer to Kojo: " + amaWallet.transfer(kojoWallet, 100.00, "1234"));
        System.out.println("Withdrawal larger than balance: " + amaWallet.withdraw(2000.00, "1234"));

        // Ama has already withdrawn GHS 50.00, so this would exceed the GHS 500 daily limit.
        System.out.println("Withdrawal that breaks the daily limit: " + amaWallet.withdraw(451.00, "1234"));

        System.out.println("PIN change: " + amaWallet.changePin("1234", "4321"));

        try {
            new MoMoWallet("Invalid Phone", "12345", "2468");
        } catch (IllegalArgumentException exception) {
            System.out.println("Invalid phone number caught: " + exception.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(amaWallet);
        System.out.println(kojoWallet);
    }
}


