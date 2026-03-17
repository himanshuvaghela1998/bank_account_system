package com.himanshu;

public class SavingsAccount extends Account {

    public SavingsAccount(int accountNumber, String holderName, double balance) {
        super(accountNumber, holderName, balance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: "+ amount);
    }

    public void withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("Withdrew: "+ amount);
        } else {
            System.out.println("Insufficient balance");
        }
    }
}
