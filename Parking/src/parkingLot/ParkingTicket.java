package parkingLot;

import ParkingSlot.ParkingSpot;
import Vehicle.Vehicle;

import java.time.LocalDateTime;
import java.util.UUID;

public class ParkingTicket {
    public final String ticketId;
    public final ParkingSpot spot;
    public final Vehicle vehicle;
    public final LocalDateTime startTime;
    public LocalDateTime endTime;

    public ParkingTicket(ParkingSpot spot, Vehicle vehicle){
        this.ticketId = UUID.randomUUID().toString();
        this.spot = spot;
        this.vehicle = vehicle;
        this.startTime = LocalDateTime.now();
    }

    public String getTicketId(){
        return ticketId;
    }
    public ParkingSpot getSpot(){
        return spot;
    }
    public Vehicle getVehicle(){
        return vehicle;
    }
    public LocalDateTime getStartTime(){
        return startTime;
    }
    public LocalDateTime getEndTime(){
        return endTime;
    }
    public void setEndTime(){
        this.endTime = LocalDateTime.now();
    }
}
