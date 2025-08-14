package Pay;
import parkingLot.ParkingTicket;

public class PerHourPayment implements Pay {
    public int calculateFee(ParkingTicket parkingTicket) {
        long duration = java.time.Duration.between(parkingTicket.endTime, parkingTicket.startTime).toHours();
        long extraCharge = duration > 1 ? duration * 2 : 0;
        switch(parkingTicket.vehicle.vehicleType){
            case Bike -> {
                return 5 + (int)extraCharge;
            }
            case Car -> {
                return 6 + (int)extraCharge;
            }
            case Truck -> {
                return 7 + (int)extraCharge;
            }
            default -> throw new IllegalArgumentException("Invalid Vehicle Type");
        }
    }
}
