package ParkingSlot;
import Vehicle.Vehicle;

public abstract class ParkingSpot {
    private final String spotId;
    public boolean isSlotAvailable;
    public Vehicle vehicle;

    public ParkingSpot(String spotId){
        this.spotId = spotId;
        this.isSlotAvailable = true;
    }
    public boolean isSlotAvailable(){
        return isSlotAvailable;
    }
    public void assignVehicle(Vehicle vehicle){
        this.vehicle = vehicle;
        this.isSlotAvailable = false;
    }
    public void removeVehicle(){
        this.vehicle = null;
        this.isSlotAvailable = true;
    }
    public Vehicle getVehicle(){
        return this.vehicle;
    }
    public String getSpotId(){
        return this.spotId;
    }
    public abstract boolean canFitVehicle(Vehicle vehicle);
}
