
package com.oibsip.atm;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String transactionType;
    private double amount;
    private String details;
    private LocalDateTime dateTime;

    public Transaction(String transactionType, double amount, String details) {
        this.transactionType = transactionType;
        this.amount = amount;
        this.details = details;
        this.dateTime = LocalDateTime.now();
    }

    public String getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public String getDetails() {
        return details;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return "Type: " + transactionType
                + " | Amount: Rs. " + amount
                + " | Details: " + details
                + " | Date: " + dateTime.format(formatter);
    }
}
