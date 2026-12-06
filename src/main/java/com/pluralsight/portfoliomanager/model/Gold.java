package com.pluralsight.portfoliomanager.model;

import java.math.BigDecimal;

public class Gold extends FixedAsset {
    private double weight;

    public Gold(String name, BigDecimal marketValue, double weight) {
        super(name, marketValue);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return String.format("Gold -%n~ Weight: %f%n~ Market Value: %.2f%n", getWeight(), getValue());
    }
}
