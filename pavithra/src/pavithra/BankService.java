package pavithra;

import java.util.*;

public class BankService {
    private List<Account> accounts = new ArrayList<>();

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void listAccounts() {
        System.out.println("----- Account List -----");
        for (Account acc : accounts) {
            System.out.println(acc.getAccountNo() + " | " + acc.getHolderName() + " | Balance: " + acc.getBalance());
        }
    }

    public void transactionReport() {
        System.out.println("----- Daily Transaction Report -----");
        for (Account acc : accounts) {
            acc.miniStatement();
            System.out.println();
        }
    }

    public Account findAccount(String accNo) {
        for (Account acc : accounts) {
            if (acc.getAccountNo().equals(accNo)) return acc;
        }
        return null;
    }
}
