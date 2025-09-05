package com.example;

import java.math.BigDecimal;

public class SimpleInterestCalculator {
    private BigDecimal principal;
    private BigDecimal interest;

    SimpleInterestCalculator(String principal, String interest) {
        this.principal = new BigDecimal(principal);
        this.interest = new BigDecimal(interest).divide(new BigDecimal(100));
    }

    public BigDecimal calculateTotalValue(int years) {
        BigDecimal interestAmount = principal.multiply(interest).multiply((new BigDecimal(years)));
        return principal.add(interestAmount);
    }
}
