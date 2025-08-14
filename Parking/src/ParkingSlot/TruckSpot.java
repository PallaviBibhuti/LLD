package ParkingSlot;

import Vehicle.Vehicle;
import Vehicle.VehicleType;

public class TruckSpot extends ParkingSpot {

    public TruckSpot(String spotId){

        super(spotId);
    }
    @Override
    public boolean canFitVehicle(Vehicle vehicle) {

        return vehicle.getVehicleType() == VehicleType.Truck;
    }
}
