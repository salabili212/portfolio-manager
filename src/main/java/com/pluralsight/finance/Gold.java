package com.pluralsight.finance;

import java.math.BigDecimal;

public class Gold extends FixedAsset {
    private final double weight;

    public Gold(String name, BigDecimal marketValue, double weight) {
        super(name, marketValue);
        this.weight = weight;
    }

    @Override
    public BigDecimal getValue() {
        return getMarketValue();
    }
}