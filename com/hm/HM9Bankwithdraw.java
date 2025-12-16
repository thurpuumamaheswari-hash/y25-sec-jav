package com.hm;
import java.util.Scanner;


	

		// Custom Exception
		class InsufficientFundsException extends Exception {
		    public InsufficientFundsException(String message) {
		        super(message);
		    }
		}

		// Bank Account Class
		class BankAccount {
		    private String accountHolder;
		    private double balance;

		    public BankAccount(String accountHolder, double balance) {
		        this.accountHolder = accountHolder;
		        this.balance = balance;
		    }

		    public double getBalance() {
		        return balance;
		    }

		    public String getAccountHolder() {
		        return accountHolder;
		    }

		    // Withdraw method
		    public void withdraw(double amount) throws InsufficientFundsException {
		        if (amount > balance) {
		            throw new InsufficientFundsException("Insufficient funds! Available balance: " + balance);
		        }
		        balance -= amount;
		        System.out.println("Withdrawal successful! Remaining balance: " + balance);
		    }

		    // Deposit method
		    public void deposit(double amount) {
		        balance += amount;
		        System.out.println("Deposit successful! Current balance: " + balance);
		    }
		}

		// Main Class
		public class HM9Bankwithdraw {
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter Account Holder Name: ");
		        String name = sc.nextLine();

		        System.out.print("Enter Initial Balance: ");
		        double initialBalance = sc.nextDouble();

		        BankAccount account = new BankAccount(name, initialBalance);

		        System.out.print("\nEnter amount to withdraw: ");
		        double withdrawAmount = sc.nextDouble();

		        try {
		            account.withdraw(withdrawAmount);
		        } catch (InsufficientFundsException e) {
		            System.out.println("Error: " + e.getMessage());
		        }

		        sc.close();
		    }
		}

