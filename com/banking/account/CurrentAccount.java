
package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    // TODO: Create constructor and call super(...).

    public CurrentAccount(String accountHolder, double balance, double overdraftLimit) {
        super(accountHolder, balance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {
        // TODO: Allow withdrawal only within the overdraft limit.
        // TODO: Update balance safely.

        if (amount < 0) {
            throw new InsufficientBalanceException("Amount should be positive");
        }
        if (getBalance() - amount < -overdraftLimit) {
            throw new InsufficientBalanceException("Insufficient balance to maintain overdraft limit.");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Remaining balance: " + getBalance());
        }
    }
}
