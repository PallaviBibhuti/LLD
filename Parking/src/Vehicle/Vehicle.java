package Vehicle;

public abstract class Vehicle {
    public String license;
    public VehicleType vehicleType;

    public Vehicle(String licenseId,VehicleType vehicleType) {
        this.license = licenseId;
        this.vehicleType = vehicleType;
    }

    public String getLicense(){
        return this.license;
    }
    public VehicleType getVehicleType(){
        return this.vehicleType;
    }
}
