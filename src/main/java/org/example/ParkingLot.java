package org.example;

import java.util.List;

public class ParkingLot {
    private List spots;
    private int floors;
    private int rows;
    private int spotsPerRow;

    public ParkingLot(int floors, int rows, int spotsPerRow) {
    }

    public boolean park(Vehicle v, int floor, int row, int spot) {
        return false;
    }

    public boolean leave(Vehicle v) {
        return false;
    }

    public int availableSpots(int floor) {
        return 0;
    }

    public int handicappedSpots(int floor) {
        return 0;
    }

    public double calculateHoursParked(Vehicle v) {
        return 0;
    }
}
