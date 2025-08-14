package parkingLot;

import ParkingSlot.ParkingSpot;
import Pay.Pay;
import Vehicle.Vehicle;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParkingLot {
    public List<ParkingFloor> parkingFloors = new ArrayList<>();
    public Pay pay;
    public Map<String, ParkingTicket> activeTickets = new HashMap<>();

    public void addFloor(ParkingFloor parkingFloor) {
        parkingFloors.add(parkingFloor);
    }
    public void setPayStrategy(Pay pay){
        this.pay = pay;
    }
    public ParkingTicket parkVehicle(Vehicle vehicle) {
        ParkingTicket parkingTicket = null;
        for(ParkingFloor parkingFloor : parkingFloors){
            List<ParkingSpot> availableSpots = parkingFloor.getParkingSpots(vehicle);
            if(!availableSpots.isEmpty()){
                ParkingSpot spot = availableSpots.get(0);
                spot.assignVehicle(vehicle);
                parkingTicket = new ParkingTicket(spot, vehicle);
                activeTickets.put(vehicle.license, parkingTicket);
                return parkingTicket;
            }
        }
        return parkingTicket;
    }
    public int unparkVehicle(ParkingTicket parkingTicket){
        activeTickets.remove(parkingTicket.vehicle);
        parkingTicket.setEndTime();
        parkingTicket.spot.removeVehicle();
        return pay.calculateFee(parkingTicket);
    }
}
