
package com.banking.service;

import com.banking.account.Account;
import com.banking.exception.*;
import com.banking.repository.AccountRepository;

public class AccountService {
    private AccountRepository<Account> repository;

    // TODO: Constructor injection for repository.
    // TODO: createAccount(Account account).
    // TODO: findAccount(int accountNumber).
    // TODO: deposit(accountNumber, amount).
    // TODO: withdraw(accountNumber, amount).
    // TODO: transfer(fromAccount, toAccount, amount).
    // TODO: Overload transfer with an additional remarks parameter.
    // TODO: Throw InvalidAccountException if an account is missing.

    public AccountService(AccountRepository<Account> repository) {
        this.repository = repository;
    }

    public void createAccount(Account account) throws InvalidAccountException {
        if (account == null)
            throw new InvalidAccountException("Incorrect account details");
        repository.addAccount(account);
    }

    public Account findAccount(String accountNumber) throws InvalidAccountException {
        if (accountNumber == null || accountNumber.isEmpty()) {
            throw new InvalidAccountException("Incorrect account details");
        }
        return repository.findAccount(accountNumber);
    }

    public void deposit(String accountNumber, double amount) throws InvalidAccountException {
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new InvalidAccountException("Account not found with number: " + accountNumber);
        }
        account.deposit(amount);
    }

    public void withdraw(String accountNumber, double amount)
            throws InvalidAccountException, InsufficientBalanceException {
        Account account = findAccount(accountNumber);
        if (account == null) {
            throw new InvalidAccountException("Account not found with number: " + accountNumber);
        }
        account.withdraw(amount);
    }

    public void transfer(String fromAccountNumber, String toAccountNumber, double amount)
            throws InvalidAccountException, InsufficientBalanceException {

        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new InvalidAccountException("Cannot transfer to the same account");
        }

        if (fromAccountNumber == null || fromAccountNumber.isEmpty() ||
                toAccountNumber == null || toAccountNumber.isEmpty()) {
            throw new InvalidAccountException("Incorrect account details");
        }

        Account fromAccount = findAccount(fromAccountNumber);
        Account toAccount = findAccount(toAccountNumber);

        if (fromAccount == null) {
            throw new InvalidAccountException("From account not found with number: " + fromAccountNumber);
        }
        if (toAccount == null) {
            throw new InvalidAccountException("To account not found with number: " + toAccountNumber);
        }

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
    }

    public void transfer(String fromAccountNumber, String toAccountNumber, double amount, String remarks)
            throws InvalidAccountException, InsufficientBalanceException {

        if (fromAccountNumber.equals(toAccountNumber)) {
            throw new InvalidAccountException("Cannot transfer to the same account");
        }

        if (fromAccountNumber == null || fromAccountNumber.isEmpty() ||
                toAccountNumber == null || toAccountNumber.isEmpty()) {
            throw new InvalidAccountException("Incorrect account details");
        }

        Account fromAccount = findAccount(fromAccountNumber);
        Account toAccount = findAccount(toAccountNumber);

        if (fromAccount == null) {
            throw new InvalidAccountException("From account not found with number: " + fromAccountNumber);
        }
        if (toAccount == null) {
            throw new InvalidAccountException("To account not found with number: " + toAccountNumber);
        }

        fromAccount.withdraw(amount);
        toAccount.deposit(amount);
        if (remarks == null || remarks.isEmpty()) {
            System.out.println("No remarks");
        } else {
            System.out.println("Transfer remarks: " + remarks);
        }
    }
}
