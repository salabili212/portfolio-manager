package com.pluralsight;

import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.Valuable;

import java.math.BigDecimal;

public class FinanceApplication {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(123, "Pam", new BigDecimal("12500"));
        Valuable account2 = new BankAccount(456, "Gary", new BigDecimal("1500"));

        BigDecimal deposit = new BigDecimal("100");
        account1.deposit(deposit);



        System.out.println("Pam's balance: $" + account1.getValue());
        System.out.println("Gary's balance: $" + account2.getValue());
    }
}