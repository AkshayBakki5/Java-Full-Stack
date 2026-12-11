package com.banking.main;

import com.banking.account.*;
import com.banking.customer.Customer;
import com.banking.repository.*;
import com.banking.service.AccountService;
import com.banking.service.TransactionService;

public class BankingApplication {
    public static void main(String[] args) {

        // TODO: Create Customer object(s).
        // TODO: Create SavingsAccount, CurrentAccount and SalaryAccount.
        // TODO: Add accounts to AccountRepository.
        // TODO: Create service objects.
        // TODO: Demonstrate deposit, withdrawal and fund transfer.
        // TODO: Use try-catch-finally for exception scenarios.
        // TODO: Display and sort transaction history.
        // TODO: Generate transaction report.

        Customer c1 = new Customer("Akshay", "akshay@gmail.com", "9948669045");
        Customer c2 = new Customer("Nani", "nani@gmail.com", "9948669046");
        Customer c3 = new Customer("Maa", "maa@gmail.com", "9948669047");
        c1.displayCustomerDetails();
        c2.displayCustomerDetails();
        c3.displayCustomerDetails();
        System.out.println();

        Account savingsAccount = new SavingsAccount(c1.getName(), 11500, 1000, 0.03);
        Account currentAccount = new CurrentAccount(c2.getName(), 25000, 5000);
        Account salaryAccount = new SalaryAccount(c3.getName(), 25000, 5000);
        System.out.println("Account details:");

        savingsAccount.displayAccountDetails();
        currentAccount.displayAccountDetails();
        salaryAccount.displayAccountDetails();
        System.out.println();

        AccountRepository<Account> accountRepository = new AccountRepository<>();

        accountRepository.addAccount(savingsAccount);
        accountRepository.addAccount(currentAccount);
        accountRepository.addAccount(salaryAccount);

        System.out.println("Account repository");
        accountRepository.displayAccounts();

        AccountService accountService = new AccountService(accountRepository);
        TransactionService transactionService = new TransactionService();

        

    }

}
