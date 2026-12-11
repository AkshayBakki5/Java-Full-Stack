package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class SavingsAccount extends Account {
    private double minimumBalance;
    private double interestRate;

    // TODO: Create constructor and call super(...).

    public SavingsAccount(String accountHolder, double balance, double minimumBalance,
            double interestRate) {
        super(accountHolder, balance);
        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {
        // TODO: Validate amount.
        // TODO: Ensure minimum balance is maintained.
        // TODO: Update balance through a protected/account method.

        if (amount < 0) {
            throw new InsufficientBalanceException("Amount should be postive");
        }
        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientBalanceException("Insufficient balance to maintain minimum balance.");
        } else {
            // update balance through a protected/account method
            setBalance(getBalance() - amount);
            System.out.println("Remaining balance: " + getBalance());
        }
    }

    // TODO: Implement calculateInterest().
    public double calculateInterest() {
        double interest = getBalance() * interestRate * 12;
        return interest;
    }
}