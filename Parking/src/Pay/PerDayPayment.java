package Pay;
import parkingLot.ParkingTicket;

import Vehicle.VehicleType;

import java.time.Duration;
import java.time.LocalDateTime;

public class PerDayPayment implements Pay {
    public int calculateFee(ParkingTicket parkingTicket) {
        long duration = Duration.between(parkingTicket.startTime, parkingTicket.endTime).toDays();
        long extraDays = duration > 1 ? duration * 15 : 0;
        switch (parkingTicket.vehicle.vehicleType) {
            case Bike -> {
                return 15 + (int)extraDays;
            }
            case Car -> {
                return 20 + (int)extraDays;
            }
            case Truck -> {
                return 25 + (int)extraDays;
            }
            default -> throw new IllegalArgumentException("Invalid Vehicle Type");
        }
    }
}
