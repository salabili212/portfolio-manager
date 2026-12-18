package com.pluralsight.finance;

import java.math.BigDecimal;

public abstract class FixedAsset implements Valuable {
    private final String name;
    private final BigDecimal marketValue;

    protected FixedAsset(String name, BigDecimal marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    protected BigDecimal getMarketValue() {
        return marketValue;
    }
}