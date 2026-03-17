package com.himanshu;

import java.util.ArrayList;
import java.util.List;

public class Bank {

    List<Account> accounts = new ArrayList<>();

    public void addAccount(Account acc) {
        accounts.add(acc);
    }

    public void showAccounts() {
        for (Account acc : accounts) {
            System.out.println("Account: " + acc.accountNumber + " Name: " + acc.holderName + " Balance: " + acc.balance);
        }
    }
}
