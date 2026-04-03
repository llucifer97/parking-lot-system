package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParkingLotTest {

    private ParkingLot parkingLot;
    private Car car;
    private Bike bike;
    private HandicappedVehicle handicappedVehicle;

    @BeforeEach
    void setUp() {
        parkingLot = new ParkingLot(3, 5, 10);
        car = new Car();
        bike = new Bike();
        handicappedVehicle = new HandicappedVehicle();
    }

    // --- park() ---

    @Test
    void parkCar_validSpot_returnsTrue() {
        assertTrue(parkingLot.park(car, 0, 0, 0));
    }

    @Test
    void parkBike_validSpot_returnsTrue() {
        assertTrue(parkingLot.park(bike, 0, 0, 1));
    }

    @Test
    void parkHandicappedVehicle_validSpot_returnsTrue() {
        assertTrue(parkingLot.park(handicappedVehicle, 0, 0, 2));
    }

    @Test
    void parkVehicle_alreadyOccupiedSpot_returnsFalse() {
        parkingLot.park(car, 0, 0, 0);
        assertFalse(parkingLot.park(bike, 0, 0, 0));
    }

    @Test
    void parkVehicle_invalidFloor_returnsFalse() {
        assertFalse(parkingLot.park(car, 99, 0, 0));
    }

    // --- leave() ---

    @Test
    void leaveVehicle_parkedVehicle_returnsTrue() {
        parkingLot.park(car, 0, 0, 0);
        assertTrue(parkingLot.leave(car));
    }

    @Test
    void leaveVehicle_notParked_returnsFalse() {
        assertFalse(parkingLot.leave(car));
    }

    @Test
    void leaveVehicle_spotBecomesAvailable() {
        parkingLot.park(car, 0, 0, 0);
        int before = parkingLot.availableSpots(0);
        parkingLot.leave(car);
        assertEquals(before + 1, parkingLot.availableSpots(0));
    }

    // --- availableSpots() ---

    @Test
    void availableSpots_emptyLot_returnsTotal() {
        assertEquals(50, parkingLot.availableSpots(0)); // 5 rows * 10 spots
    }

    @Test
    void availableSpots_afterParking_decreasesByOne() {
        int before = parkingLot.availableSpots(0);
        parkingLot.park(car, 0, 0, 0);
        assertEquals(before - 1, parkingLot.availableSpots(0));
    }

    @Test
    void availableSpots_differentFloors_areIndependent() {
        parkingLot.park(car, 0, 0, 0);
        assertEquals(50, parkingLot.availableSpots(1));
    }

    // --- handicappedSpots() ---

    @Test
    void handicappedSpots_afterParkingHandicapped_decreases() {
        int before = parkingLot.handicappedSpots(0);
        parkingLot.park(handicappedVehicle, 0, 0, 0);
        assertEquals(before - 1, parkingLot.handicappedSpots(0));
    }

    @Test
    void handicappedSpots_normalCarDoesNotAffect() {
        int before = parkingLot.handicappedSpots(0);
        parkingLot.park(car, 0, 0, 1);
        assertEquals(before, parkingLot.handicappedSpots(0));
    }

    // --- calculateHoursParked() ---

    @Test
    void calculateHoursParked_afterParking_returnsPositive() {
        parkingLot.park(car, 0, 0, 0);
        double hours = parkingLot.calculateHoursParked(car);
        assertTrue(hours >= 0);
    }

    @Test
    void calculateHoursParked_vehicleNotParked_returnsZero() {
        assertEquals(0, parkingLot.calculateHoursParked(car));
    }
}
