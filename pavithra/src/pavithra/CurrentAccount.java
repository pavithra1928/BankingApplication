package pavithra;

public class CurrentAccount extends Account {
    private double overdraftLimit;
    private double serviceCharge;

    public CurrentAccount(String accountNo, String holderName, double balance, double overdraftLimit, double serviceCharge) {
        super(accountNo, holderName, balance);
        this.overdraftLimit = overdraftLimit;
        this.serviceCharge = serviceCharge;
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= -overdraftLimit) {
            setBalance(getBalance() - amount - serviceCharge);
            transactions.add("Withdrawn: " + amount + " + Service Charge: " + serviceCharge + " | Balance: " + getBalance());
        } else {
            transactions.add("Withdrawal failed. Overdraft limit exceeded.");
        }
    }
}

