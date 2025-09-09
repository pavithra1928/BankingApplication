package pavithra;

import java.util.Scanner;

public class BankAppMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankService bankService = new BankService();
        int choice;

        do {
            System.out.println("\n===== Banking Application =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. List Accounts");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Transfer");
            System.out.println("7. Mini Statement");
            System.out.println("8. Daily Transaction Report");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter Account No: ");
                    String accNo = sc.next();
                    System.out.print("Enter Holder Name: ");
                    String name = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    System.out.print("Enter Interest Rate: ");
                    double rate = sc.nextDouble();
                    System.out.print("Enter Min Balance: ");
                    double minBal = sc.nextDouble();

                    bankService.addAccount(new SavingsAccount(accNo, name, bal, rate, minBal));
                    System.out.println("Savings Account Created!");
                    break;
                }
                case 2: {
                    System.out.print("Enter Account No: ");
                    String accNo = sc.next();
                    System.out.print("Enter Holder Name: ");
                    String name = sc.next();
                    System.out.print("Enter Initial Balance: ");
                    double bal = sc.nextDouble();
                    System.out.print("Enter Overdraft Limit: ");
                    double od = sc.nextDouble();
                    System.out.print("Enter Service Charge: ");
                    double scg = sc.nextDouble();

                    bankService.addAccount(new CurrentAccount(accNo, name, bal, od, scg));
                    System.out.println("Current Account Created!");
                    break;
                }
                case 3:
                    bankService.listAccounts();
                    break;

                case 4: {
                    System.out.print("Enter Account No: ");
                    String accNo = sc.next();
                    Account acc = bankService.findAccount(accNo);
                    if (acc != null) {
                        System.out.print("Enter Deposit Amount: ");
                        double amt = sc.nextDouble();
                        acc.deposit(amt);
                        System.out.println("Deposit Successful!");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 5: {
                    System.out.print("Enter Account No: ");
                    String accNo = sc.next();
                    Account acc = bankService.findAccount(accNo);
                    if (acc != null) {
                        System.out.print("Enter Withdraw Amount: ");
                        double amt = sc.nextDouble();
                        acc.withdraw(amt);
                        System.out.println("Withdrawal Done!");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 6: {
                    System.out.print("Enter From Account No: ");
                    String from = sc.next();
                    System.out.print("Enter To Account No: ");
                    String to = sc.next();
                    Account accFrom = bankService.findAccount(from);
                    Account accTo = bankService.findAccount(to);
                    if (accFrom != null && accTo != null) {
                        System.out.print("Enter Transfer Amount: ");
                        double amt = sc.nextDouble();
                        System.out.print("Enter Remark: ");
                        String remark = sc.next();
                        accFrom.transfer(accTo, amt, remark);
                        System.out.println("Transfer Successful!");
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 7: {
                    System.out.print("Enter Account No: ");
                    String accNo = sc.next();
                    Account acc = bankService.findAccount(accNo);
                    if (acc != null) {
                        acc.miniStatement();
                    } else {
                        System.out.println("Account not found!");
                    }
                    break;
                }
                case 8:
                    bankService.transactionReport();
                    break;

                case 0:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
