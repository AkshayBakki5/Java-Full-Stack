
package com.banking.transaction;

import java.time.LocalDateTime;

public class Transaction {
    private static int transcationCount = 100;
    private String transactionId;
    private int accountNumber;
    private String transactionType;
    private double amount;
    private LocalDateTime transactionDate;

    // TODO: Create constructor; initialize transactionDate.
    // TODO: Generate getters.
    // TODO: Override toString() to format transaction details.
    public Transaction(int accountNumber, String transactionType, double amount) {
        this.transactionId = "TX" + ++transcationCount;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.transactionDate = LocalDateTime.now();
    }

    public String getTransactionId() {
        return transactionId;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", accountNumber='" + accountNumber + '\'' +
                ", transactionType='" + transactionType + '\'' +
                ", amount=" + amount +
                ", transactionDate=" + transactionDate +
                '}';
    }

}
