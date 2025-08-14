package ParkingSlot;

import Vehicle.VehicleType;

public class ParkingSpotFactory {
    public static ParkingSpot CreateSpot(ParkingSpotType parkingSpotType, String spotId){
        ParkingSpot parkingSpot = null;
        switch (parkingSpotType){
            case BikeSpot -> parkingSpot= new BikeSpot(spotId);
            case CarSpot -> parkingSpot = new CarSpot(spotId);
            case TruckSpot -> parkingSpot = new TruckSpot(spotId);
            default -> throw new IllegalArgumentException("Unknown VehicleType");
        }
        return parkingSpot;
    }
}
