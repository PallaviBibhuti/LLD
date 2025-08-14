package ParkingSlot;

import Vehicle.Vehicle;
import Vehicle.VehicleType;

public class BikeSpot extends ParkingSpot {

    public BikeSpot(String spotId){
        super(spotId);
    }
    @Override
    public boolean canFitVehicle(Vehicle vehicle) {
        return vehicle.getVehicleType() == VehicleType.Bike;
    }
}
