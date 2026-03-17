package com.himanshu;

public abstract class Account implements AccountOperations {
    protected int accountNumber;
    protected String holderName;
    protected double balance;

    public Account(int accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public void showBalance() {
        System.out.println("Balance: " + balance);
    }
}
