package com.pluralsight.finance;

import java.math.BigDecimal;

public class CreditCard implements Valuable {
    private final int accountNumber;
    private final String name;
    private BigDecimal balance;

    public CreditCard(int accountNumber, String name, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public void charge(BigDecimal amount) {
        balance = balance.add(amount);
    }

    public void pay(BigDecimal amount) {
        balance = balance.subtract(amount);
    }

    @Override
    public BigDecimal getValue() {
        return balance.negate();
    }
}