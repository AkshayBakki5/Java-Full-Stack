
package com.banking.account;

import com.banking.exception.InsufficientBalanceException;

public class SalaryAccount extends Account {
    private double minimumBalance;

    // TODO: Create constructor and call super(...).

    public SalaryAccount(String accountHolder, double balance, double minimumBalance) {
        super(accountHolder, balance);
        this.minimumBalance = minimumBalance;
    }

    @Override
    public void withdraw(double amount)
            throws InsufficientBalanceException {
        // TODO: Implement salary-account withdrawal rules.
        if (amount < 0) {
            throw new InsufficientBalanceException("Amount should be postive");
        }
        if (getBalance() - amount < minimumBalance) {
            throw new InsufficientBalanceException("Insufficient balance to maintain minimum balance.");
        } else {
            setBalance(getBalance() - amount);
            System.out.println("Remaining balnace: " + getBalance());
        }
    }
}