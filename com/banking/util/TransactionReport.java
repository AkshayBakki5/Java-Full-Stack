package com.banking.util;

import com.banking.transaction.Transaction;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class TransactionReport {
    public void generateReport(List<Transaction> transactions) {
        // TODO: Open transactions.txt using try-with-resources.
        // TODO: Write each transaction to the file.
        // TODO: Catch and report IOException.
        try (FileWriter writer = new FileWriter("transactions.txt")) {
            for (Transaction transaction : transactions) {
                writer.write(transaction.toString());
                writer.write(System.lineSeparator());
            }
            System.out.println("Transaction report generated successfully.");
        } catch (IOException e) {
            System.err.println("Error writing to transactions.txt: " + e.getMessage());
        }
    }
}