package com.pm.lab9;

import java.sql.Date;

public class Transaction {

    private String accountNumber;
    private Date date = new Date(System.currentTimeMillis());
    private String type;
    private Double amount;

    public Transaction(String accountNumber, String type, Double amount) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
    }

    public String getAccountNumber() { return accountNumber; }

    public Date getDate() { return date; }

    public String getType() { return type; }

    public Double getAmount() { return amount; }
    
}
