package parkingLot;

import ParkingSlot.ParkingSpot;
import Vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    public final int floorNumber;
    public final List<ParkingSpot> parkingSpots;

    public ParkingFloor(int floorNumber, List<ParkingSpot> parkingSpots) {
        this.floorNumber = floorNumber;
        this.parkingSpots = parkingSpots;
    }
    public List<ParkingSpot> getParkingSpots(Vehicle vehicle) {
        List<ParkingSpot> availableParkingSpots = new ArrayList<>();
        for (ParkingSpot parkingSpot : this.parkingSpots) {
            if(parkingSpot.isSlotAvailable && parkingSpot.canFitVehicle(vehicle)) {
                availableParkingSpots.add(parkingSpot);
            }
        }
        return availableParkingSpots;
    }
    public int getFloorNumber() {
        return floorNumber;
    }
}
