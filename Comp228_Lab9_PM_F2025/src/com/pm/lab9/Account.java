package com.pm.lab9;

import java.sql.Date;
import java.util.HashSet;

public class Account {

    private String accountNumber;
    private Date date = new Date(System.currentTimeMillis());
    private Double balance;

    HashSet<Transaction> transactions = new HashSet<>();
    
    public Account(String accountNumber, Double initialBalance) {
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }

    public Date getDate() { return date; }

    public double getBalance() { return balance; }

    public HashSet<Transaction> getTransactions() { return transactions; }
    
    public int getTransactionsCount() { return transactions.size(); }
    
    public void deposit(Double amount) { 
    	if (amount > 0) balance += amount; 
    }

    public boolean withdraw(Double amount) {
        boolean sufficientFunds = amount <= balance;
        if (sufficientFunds) balance -= amount;
        return sufficientFunds;
    }

    public void addTransaction(String type, Double amount) { 
    	transactions.add(new Transaction(accountNumber, type, amount));
    }

}
