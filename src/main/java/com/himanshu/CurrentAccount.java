package com.himanshu;

public class CurrentAccount extends Account {

    public CurrentAccount(int accountNumber, String holderName, double amount) {
        super(accountNumber, holderName, amount);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: "+ amount);
    }

    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrew: "+ amount);
    }
}
