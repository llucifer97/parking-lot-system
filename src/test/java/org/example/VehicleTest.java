package org.example;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    // --- getType() ---

    @Test
    void car_getType_returnsNonNull() {
        assertNotNull(new Car().getType());
    }

    @Test
    void bike_getType_returnsNonNull() {
        assertNotNull(new Bike().getType());
    }

    @Test
    void handicappedVehicle_getType_returnsNonNull() {
        assertNotNull(new HandicappedVehicle().getType());
    }

    @Test
    void vehicleTypes_areDistinct() {
        assertNotEquals(new Car().getType(), new Bike().getType());
        assertNotEquals(new Car().getType(), new HandicappedVehicle().getType());
        assertNotEquals(new Bike().getType(), new HandicappedVehicle().getType());
    }

    // --- setParkedTime() / getParkedTime() ---

    @Test
    void setParkedTime_then_getParkedTime_returnsNonNull() {
        Car car = new Car();
        car.setParkedTime();
        assertNotNull(car.getParkedTime());
    }

    @Test
    void setParkedTime_setsCurrentTime() {
        Car car = new Car();
        LocalDateTime before = LocalDateTime.now();
        car.setParkedTime();
        LocalDateTime after = LocalDateTime.now();
        LocalDateTime parked = car.getParkedTime();
        assertFalse(parked.isBefore(before));
        assertFalse(parked.isAfter(after));
    }

    // --- calculateCost() ---

    @Test
    void vehicle_calculateCost_delegatesToPayment() {
        Car car = new Car();
        double cost = car.calculateCost(2.0);
        assertTrue(cost >= 0);
    }
}
