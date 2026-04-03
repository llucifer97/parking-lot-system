package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentTest {

    // --- CarPayment ---

    @Test
    void carPayment_positiveHours_returnsPositiveCost() {
        Payment payment = new CarPayment();
        assertTrue(payment.calculateCost(2.0) > 0);
    }

    @Test
    void carPayment_zeroHours_returnsZero() {
        Payment payment = new CarPayment();
        assertEquals(0, payment.calculateCost(0));
    }

    // --- BikePayment ---

    @Test
    void bikePayment_positiveHours_returnsPositiveCost() {
        Payment payment = new BikePayment();
        assertTrue(payment.calculateCost(2.0) > 0);
    }

    @Test
    void bikePayment_zeroHours_returnsZero() {
        Payment payment = new BikePayment();
        assertEquals(0, payment.calculateCost(0));
    }

    // --- HandicappedPayment ---

    @Test
    void handicappedPayment_positiveHours_returnsPositiveCost() {
        Payment payment = new HandicappedPayment();
        assertTrue(payment.calculateCost(2.0) > 0);
    }

    @Test
    void handicappedPayment_zeroHours_returnsZero() {
        Payment payment = new HandicappedPayment();
        assertEquals(0, payment.calculateCost(0));
    }

    @Test
    void handicappedPayment_costsLessThanCar_sameHours() {
        Payment car = new CarPayment();
        Payment handicapped = new HandicappedPayment();
        assertTrue(handicapped.calculateCost(3.0) < car.calculateCost(3.0));
    }

    @Test
    void bikePayment_costsLessThanCar_sameHours() {
        Payment car = new CarPayment();
        Payment bike = new BikePayment();
        assertTrue(bike.calculateCost(3.0) < car.calculateCost(3.0));
    }
}
