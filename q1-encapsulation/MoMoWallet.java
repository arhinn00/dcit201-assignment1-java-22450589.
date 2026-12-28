public class MoMoWallet {
    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!checkPhone(phoneNumber)) {
            throw new IllegalArgumentException("Phone must be 10 digits starting with 0");
        }
        if (!checkPin(pin)) {
            throw new IllegalArgumentException("PIN must be 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    private boolean checkPhone(String s) {
        if (s == null || s.length() != 10 || s.charAt(0) != '0') {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private boolean checkPin(String s) {
        if (s == null || s.length() != 4) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance = balance + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0 || amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        boolean ok = this.withdraw(amount, pin);
        if (!ok) {
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!this.pin.equals(oldPin)) {
            return false;
        }
        if (!checkPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        String first = phoneNumber.substring(0, 3);
        String last = phoneNumber.substring(7);
        return first + "****" + last;
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}