package com.banking.account;

import com.banking.exception.InsufficientBalanceException;
import com.banking.transaction.TransactionOperations;

public abstract class Account
        implements TransactionOperations, Comparable<Account> {
    private static int accountNumberCounter = 1000;
    private String accountNumber;
    private String accountHolder;
    private double balance;

    // TODO: Create parameterized constructor.
    // TODO: Generate getters; do not expose a public balance setter.
    // TODO: Implement deposit() with input validation.
    // TODO: Declare abstract withdraw().
    // TODO: Implement compareTo() to sort by account number.
    // TODO: Add displayAccountDetails().

    public Account(String accountHolder, double balance) {
        this.accountNumber = "ACC" + ++accountNumberCounter;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }
    @Override 
    public void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Amount should be positive");
        } else {
            balance += amount;
            System.out.println("Amount deposited successfully\n Balance:" + balance);
        }
    }

    public abstract void withdraw(double amount) throws InsufficientBalanceException;

    @Override
    public int compareTo(Account other) {
        return this.accountNumber.compareTo(other.accountNumber);
    }

    public void displayAccountDetails() {
        System.out.println(
                "Account holder: " + accountHolder + " Account number: " + accountNumber + " Balance: " + balance);
    }

}
