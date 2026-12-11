package com.banking.repository;

import com.banking.account.Account;
import java.util.HashMap;
import java.util.Map;

public class AccountRepository<T extends Account> {
    private Map<String, T> accounts = new HashMap<>();

    public void addAccount(T account) {
        // TODO: Store account using account number as key.
        accounts.put(account.getAccountNumber(), account);

    }

    public T findAccount(String accountNumber) {
        if (accounts.containsKey(accountNumber)) {
            return accounts.get(accountNumber);
        } else {
            return null;
        }
    }

    public void deleteAccount(String accountNumber) {
        // TODO: Remove account.
        if (accounts.containsKey(accountNumber))
            accounts.remove(accountNumber);
        else
            System.out.println("Account not found with number: " + accountNumber);
    }

    public void displayAccounts() {

        for (Map.Entry<String, T> account : accounts.entrySet()) {
            T acc = account.getValue();

            System.out.println("Account Holder name: " + acc.getAccountHolder()
                    + " Account number: " + acc.getAccountNumber()
                    + " Balance: " + acc.getBalance());
        }
    }
}
