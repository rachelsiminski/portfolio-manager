package com.pluralsight.portfoliomanager.model;

import java.math.BigDecimal;

public interface Valuable {
    BigDecimal getValue();
    String getName();
    String toString();
}
