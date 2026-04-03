package org.example;

import java.time.LocalDateTime;

public abstract class Vehicle {
    protected Payment payment;
    protected LocalDateTime parkedTime;

    public abstract String getType();

    public double calculateCost(double hours) {
        return 0;
    }

    public void setParkedTime() {
    }

    public LocalDateTime getParkedTime() {
        return null;
    }
}
