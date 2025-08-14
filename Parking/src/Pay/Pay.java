package Pay;
import parkingLot.ParkingTicket;

import Vehicle.VehicleType;

import java.time.LocalDateTime;

public interface Pay {
    public int calculateFee(ParkingTicket parkingTicket);
}
