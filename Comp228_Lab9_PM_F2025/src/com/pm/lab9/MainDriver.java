package com.pm.lab9;

import java.util.Iterator;
import java.util.Scanner;

public class MainDriver {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);

		Account account = new Account("123456789", 0.00);		

		// Display account information
		System.out.println("\n┌──── Account Information ────┐\n" +
						   "├──────────────┬──────────────┤\n" +
						   "│  Account No. │   Balance    │\n" +
						   "├──────────────┼──────────────┤");
		System.out.println(String.format("│ %12s │ %12s │",
							account.getAccountNumber(),
							String.format("$%,.2f", account.getBalance())));
		System.out.println("└──────────────┴──────────────┘");
					

		// Input transactions
		System.out.println("\n┌───────────────────── Inputting Account Transactions ────────────────────┐\n" +
							 "├─────────────────────────────────────────────────────────────────────────┘");
		while (account.getTransactionsCount() < 8) {
			
			System.out.print("│ Is this a Debit or Credit for transaction #" + (account.getTransactionsCount() + 1) + "? (+/-): ");
			String type = scanner.next();

			// Validate transaction type
			if (!type.equalsIgnoreCase("+") && !type.equalsIgnoreCase("-")) {
				System.out.println("│ Invalid transaction type. Please enter '+' for Debit or '-' for Credit.\n" +
								   "├─────────────────────────────────────────────────────────────────────────┤");
				continue;
			}

			if (type.equalsIgnoreCase("+")) type = "debit";
			else type = "credit";
			
			// Input transaction amount
			System.out.print("│ Enter " + type + " amount for transaction: ");
			try {				
				double amount = scanner.nextDouble();
				account.addTransaction(type, Math.abs(amount));
			} catch (Exception e) {
				System.out.println("│ Invalid transaction amount. Please enter a correct number.");
				scanner.next();
			}
			System.out.println("├─────────────────────────────────────────────────────────────────────────┤");
		}
		scanner.close();
		System.out.println("└─────────────────────────────────────────────────────────────────────────┘");


		// Display the amount of transactions inside of the HashSet
		System.out.println("\nThere are " + account.getTransactionsCount() + " transactions to process...\n");


		// Display transaction processing header
		System.out.println("┌────────────┬─────────────┬───────────────┬───────────────┬────────────────┐\n" +
						   "│    Date    │ Account No. │     Debit     │     Credit    │     Balance    │\n" +
						   "├────────────┼─────────────┼───────────────┼───────────────┼────────────────┤");	
		System.out.println(String.format("│ %10s │ %11s │ %13s │ %13s │ %14s │",
					account.getDate(),
					account.getAccountNumber(),
					"",
					"",
					String.format("$%,.2f", account.getBalance())));

		// Iterate through transactions
		Iterator<Transaction> iTransactions = account.getTransactions().iterator();
		while (iTransactions.hasNext()) {

			// Get next transaction
			Transaction transaction = iTransactions.next();

			// Get transaction type and amount
			String type = transaction.getType();
			double amount = transaction.getAmount();

			// Process deposit
			if (type.equalsIgnoreCase("debit")) {
				
				// Deposit funds
				account.deposit(amount);

				System.out.println(String.format("│ %10s │ %11s │ %13s │ %13s │ %14s │ (Success: Funds Deposited)",
					transaction.getDate(),
					transaction.getAccountNumber(),
					String.format("$%,.2f", amount),
					"",
					String.format("$%,.2f", account.getBalance())));

			// Process withdrawal
			} else if (type.equalsIgnoreCase("credit")) {
				
				// Withdraw funds
				boolean success = account.withdraw(amount);

				System.out.print(String.format("│ %10s │ %11s │ %13s │ %13s │ %14s │",
									    transaction.getDate(),
									    transaction.getAccountNumber(),
									    "",
										String.format("$%,.2f", amount),
										String.format("$%,.2f", account.getBalance())));
				if (success) System.out.print(" (Success: Funds Withdrawn)\n");
				else System.out.print(" (Failed: Insufficient Funds)\n");

			// Unknown transaction type
			} else {
				System.out.println(String.format("│ %10s │ %11s │ %13s │ %13s │ %14s │ (Error: Unknown transaction type)",
									    transaction.getDate(),
									    transaction.getAccountNumber(),
									    "",
										"",
										String.format("$%,.2f", account.getBalance())));
			}
		}

		System.out.println("└────────────┴─────────────┴───────────────┴───────────────┴────────────────┘\n");

	}

}
