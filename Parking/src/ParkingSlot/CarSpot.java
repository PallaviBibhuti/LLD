package ParkingSlot;

import Vehicle.Vehicle;
import Vehicle.VehicleType;

public class CarSpot extends ParkingSpot {

    public CarSpot(String spotId){

        super(spotId);
    }
    @Override
    public boolean canFitVehicle(Vehicle vehicle) {

        return vehicle.getVehicleType() == VehicleType.Car;
    }
}
