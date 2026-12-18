package com.pluralsight;

import com.pluralsight.finance.BankAccount;
import com.pluralsight.finance.Valuable;
import com.pluralsight.finance.CreditCard;
import com.pluralsight.finance.Portfolio;

import java.math.BigDecimal;

public class FinanceApplication {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(123, "Pam", new BigDecimal("12500"));
        Valuable account2 = new BankAccount(456, "Gary", new BigDecimal("1500"));

        BigDecimal deposit = new BigDecimal("100");
        account1.deposit(deposit);



        System.out.println("Pam's balance: $" + account1.getValue());
        System.out.println("Gary's balance: $" + account2.getValue());

        Portfolio portfolio = new Portfolio("My Portfolio", "Suliman");
        portfolio.add(account1);
        portfolio.add(account2);
        portfolio.add(new CreditCard(789, "Suliman", new BigDecimal("500")));

        System.out.println("Net value: " + portfolio.getValue());
        System.out.println("Highest value: " + portfolio.getMostValuable().getValue());
        System.out.println("Lowest value: " + portfolio.getLeastValuable().getValue());
    }
}