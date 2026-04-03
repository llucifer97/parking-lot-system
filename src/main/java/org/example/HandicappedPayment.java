package org.example;

public class HandicappedPayment extends Payment {
    @Override
    public double calculateCost(double hours) {
        return 0;
    }
}
