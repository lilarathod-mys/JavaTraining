package com.bri8.topic2.oop;

// Session 2, Slides 8-11: Encapsulation
// Fields are private; controlled access is provided through public methods.
// This protects the object's data and allows validation.
public class EncapsulationDemo {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("ACC-1001", 500);

        account.deposit(250);
        account.withdraw(100);
        account.withdraw(10_000);   // rejected by the validation inside withdraw()

        System.out.println("Account: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());
    }
}

class BankAccount {
    private final String accountNumber;
    private double balance;          // hidden from the outside world

    BankAccount(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        if (openingBalance >= 0) {
            this.balance = openingBalance;
        }
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Withdrawal rejected: insufficient balance or invalid amount.");
        }
    }
}
