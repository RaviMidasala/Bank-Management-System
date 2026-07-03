package model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class BankAccount implements Serializable {
    private String accountNumber;
    private String accountHolder;
    private int pin;
    private double balance;
    private ArrayList<Transaction> transactions;

    public BankAccount(String accountNumber, String accountHolder, int pin, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.pin = pin;
        this.balance = balance;

        transactions = new ArrayList<>();
        transactions.add(new Transaction("Account Created", balance, LocalDateTime.now()));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return accountHolder;
    }

    public int getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    public void deposit(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid Amount");
        }
        balance += amount;
        transactions.add(new Transaction("Deposit", amount, LocalDateTime.now()));
    }

    public void withdraw(double amount) throws Exception {
        if (amount > balance) {
            throw new Exception("Insufficient Balance");
        }
        balance -= amount;
        transactions.add(new Transaction("withdraw", amount, LocalDateTime.now()));
    }

    public void transfer(
            BankAccount receiver,
            double amount)
            throws Exception {

        withdraw(amount);

        receiver.balance += amount;

        receiver.transactions.add(new Transaction(  "Money Received",amount,LocalDateTime.now()));

        transactions.add(new Transaction("Money Transferred",amount,LocalDateTime.now()));
    }

    public void showMiniStatement() {

        System.out.println("\n----- Mini Statement -----");

        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    @Override
    public String toString() {
        return accountNumber +
                " | " +
                accountHolder +
                " | ₹" +
                balance;
    }
}
