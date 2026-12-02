package packages.transaction;
public class Account {
    int accountNumber;
    double balance;
    public Account(int accNo, double bal) {
        accountNumber = accNo;
        balance = bal;
    }
    public void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: Rs. " + amount);
    }
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn: Rs. " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    public int getAccountNumber() {
        return accountNumber;
    }
    public double getBalance() {
        return balance;
    }
}


package packages.reports;

import packages.transaction.Account;

public class Report {
    public void generateReport(Account a) {
        System.out.println("\n--- Transaction Report ---");
        System.out.println("Account Number: " + a.getAccountNumber());
        System.out.println("Balance: Rs. " + a.getBalance());
    }
}


import packages.transaction.Account;
import packages.reports.Report;
public class Main{
    public static void main(String[] args) {

        Account a = new Account(101, 5000);

        a.deposit(2000);
        a.withdraw(1000);

        Report r = new Report();
        r.generateReport(a);

        System.out.println("\nName:Swathi C P");
        System.out.println("USN:1BM26CS555-T");
    }
}


