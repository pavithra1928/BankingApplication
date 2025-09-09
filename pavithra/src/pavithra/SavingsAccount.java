package pavithra;

public class SavingsAccount extends Account {
    private double interestRate;
    private double minBalance;

    public SavingsAccount(String accountNo, String holderName, double balance, double interestRate, double minBalance) {
        super(accountNo, holderName, balance);
        this.interestRate = interestRate;
        this.minBalance = minBalance;
    }

    @Override
    public void withdraw(double amount) {
        if (getBalance() - amount >= minBalance) {
            setBalance(getBalance() - amount);
            transactions.add("Withdrawn: " + amount + " | Balance: " + getBalance());
        } else {
            transactions.add("Withdrawal failed. Min balance rule violated.");
        }
    }
}

