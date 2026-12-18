package com.pluralsight.finance;

import java.math.BigDecimal;

public class BankAccount implements Valuable {
    private final int accountNumber;
    private final String name;
    private BigDecimal balance;

    public BankAccount(int accountNumber, String name, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public void deposit(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public void withdraw(BigDecimal amount) {
        balance = balance.subtract(amount);
    }

    @Override
    public BigDecimal getValue() {
        return balance;
    }
}