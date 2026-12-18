package com.pluralsight.finance;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Portfolio {
    private final String name;
    private final String owner;
    private final List<Valuable> assets = new ArrayList<>();

    public Portfolio(String name, String owner) {
        this.name = name;
        this.owner = owner;
    }

    public void add(Valuable asset) {
        assets.add(asset);
    }

    public BigDecimal getValue() {
        BigDecimal total = BigDecimal.ZERO;

        for (Valuable asset : assets) {
            total = total.add(asset.getValue());
        }

        return total;
    }

    public Valuable getMostValuable() {
        return assets.stream()
                .max(Comparator.comparing(Valuable::getValue))
                .orElse(null);
    }

    public Valuable getLeastValuable() {
        return assets.stream()
                .min(Comparator.comparing(Valuable::getValue))
                .orElse(null);
    }
}