package com.himanshu;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        Account acc1 = new SavingsAccount(101, "Himanshu", 10000);
        Account acc2 = new CurrentAccount(102, "Rahul", 14000);

        bank.addAccount(acc1);
        bank.addAccount(acc2);

        acc1.deposit(2000);
        acc1.withdraw(500);

        acc2.deposit(3000);

        bank.showAccounts();
    }
}