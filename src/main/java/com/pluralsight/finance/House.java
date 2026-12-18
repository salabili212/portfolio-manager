package com.pluralsight.finance;

import java.math.BigDecimal;

public class House extends FixedAsset {
    private final int yearBuilt;
    private final int squareFeet;
    private final int bedrooms;

    public House(String name, BigDecimal marketValue, int yearBuilt,
                 int squareFeet, int bedrooms) {
        super(name, marketValue);
        this.yearBuilt = yearBuilt;
        this.squareFeet = squareFeet;
        this.bedrooms = bedrooms;
    }

    @Override
    public BigDecimal getValue() {
        return getMarketValue();
    }
}