package com.banking.service;

import com.banking.transaction.Transaction;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class TransactionService {
    private List<Transaction> transactions = new ArrayList<>();
    private Queue<Transaction> pendingTransactions = new LinkedList<>();

    public void addTransaction(Transaction transaction) {
        // TODO: Add to transaction history.
        transactions.add(transaction);
    }
    

    public void displayTransactions() {
        // TODO: Iterate and display transaction history.
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }

    public List<Transaction> getTransactions() {
        return new ArrayList<>(transactions);
    }

    public void addPendingTransaction(Transaction transaction) {
        // TODO: Add to pending queue.
        pendingTransactions.offer(transaction);
    }

    public void processTransactions() {
        // TODO: Process items in FIFO order using poll().
        while (!pendingTransactions.isEmpty()) {
            Transaction transaction = pendingTransactions.poll();
            // Process the transaction (e.g., execute it)
            System.out.println("Processing transaction: " + transaction);
            // After processing, add to transaction history
            addTransaction(transaction);
        }
    }

    public void sortByAmount() {
        // TODO: Sort using Comparator.comparingDouble(...).
        transactions.sort((t1, t2) -> Double.compare(t1.getAmount(), t2.getAmount()));
    }
}