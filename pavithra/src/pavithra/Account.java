package pavithra;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    private String accountNo;
    private String holderName;
    private double balance;
    private LocalDate openedDate;
    protected List<String> transactions = new ArrayList<>();

    public Account(String accountNo, String holderName, double balance) {
        this.accountNo = accountNo;
        this.holderName = holderName;
        this.balance = balance;
        this.openedDate = LocalDate.now();
        transactions.add("Account created with balance: " + balance);
    }

    // Encapsulation
    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public String getHolderName() {
        return holderName;
    }

    public LocalDate getOpenedDate() {
        return openedDate;
    }

    // Common methods
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            transactions.add("Deposited: " + amount + " | Balance: " + balance);
        }
    }

    public abstract void withdraw(double amount); // overridden in subclasses

    // Overloaded transfer methods
    public void transfer(Account toAcc, double amount) {
        transfer(toAcc, amount, "Immediate transfer");
    }

    public void transfer(Account toAcc, double amount, String remark) {
        if (balance >= amount) {
            this.withdraw(amount);
            toAcc.deposit(amount);
            transactions.add("Transferred: " + amount + " to " + toAcc.getAccountNo() + " | Remark: " + remark);
        } else {
            transactions.add("Transfer failed. Insufficient balance.");
        }
    }

    public void miniStatement() {
        System.out.println("Mini Statement for " + holderName + " (" + accountNo + ")");
        transactions.forEach(System.out::println);
    }
}

