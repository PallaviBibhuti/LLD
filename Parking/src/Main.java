import ParkingSlot.ParkingSpot;
import ParkingSlot.ParkingSpotFactory;
import ParkingSlot.ParkingSpotType;
import Pay.PerDayPayment;
import Vehicle.Vehicle;
import Vehicle.Car;
import Vehicle.Bike;
import Vehicle.Truck;
import parkingLot.ParkingFloor;
import parkingLot.ParkingLot;
import parkingLot.ParkingTicket;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<ParkingSpot> parkingSpotsFloor1 = List.of(
            ParkingSpotFactory.CreateSpot(ParkingSpotType.BikeSpot, "101"),
            ParkingSpotFactory.CreateSpot(ParkingSpotType.CarSpot, "102"),
            ParkingSpotFactory.CreateSpot(ParkingSpotType.TruckSpot, "103")
        );
        List<ParkingSpot> parkingSpotsFloor2 = List.of(
                ParkingSpotFactory.CreateSpot(ParkingSpotType.CarSpot, "201"),
                ParkingSpotFactory.CreateSpot(ParkingSpotType.CarSpot, "202"),
                ParkingSpotFactory.CreateSpot(ParkingSpotType.TruckSpot, "203")
                );
        ParkingFloor parkingFloor1 = new ParkingFloor(1,parkingSpotsFloor1);
        ParkingFloor parkingFloor2 = new ParkingFloor(2,parkingSpotsFloor2);

        ParkingLot parkingLot = new ParkingLot();
        parkingLot.addFloor(parkingFloor1);
        parkingLot.addFloor(parkingFloor2);

        parkingLot.setPayStrategy(new PerDayPayment());

        Vehicle vehicle1 = new Car("Car123");
        Vehicle vehicle2 = new Bike("Bike123");
        Vehicle vehicle3 = new Truck("Truck123");
        Vehicle vehicle4 = new Car("Car1234");

        ParkingTicket ticket1 = parkingLot.parkVehicle(vehicle1);
        System.out.println("Parking Ticket 1: " + ticket1.toString());
        ParkingTicket ticket2 = parkingLot.parkVehicle(vehicle2);
        System.out.println("Parking Ticket 2: " + ticket2.toString());
        ParkingTicket ticket3 = parkingLot.parkVehicle(vehicle3);
        System.out.println("Parking Ticket 2: " + ticket3.toString());
        ParkingTicket ticket4 = parkingLot.parkVehicle(vehicle4);
        System.out.println("Parking Ticket 3: " + ticket4.toString());

        int count =0;
        for(ParkingFloor parkingFloor: parkingLot.parkingFloors){
            for( ParkingSpot spotsOnEachFloor : parkingFloor.parkingSpots){
                if(spotsOnEachFloor.isSlotAvailable){count++;}
            }
        }
        System.out.println("Available spots after parking 4 vehicles" + count );

        int amount = parkingLot.unparkVehicle(ticket1);
        int unparkcount =0;
        for(ParkingFloor parkingFloor: parkingLot.parkingFloors){
            for( ParkingSpot spotsOnEachFloor : parkingFloor.parkingSpots){
                if(spotsOnEachFloor.isSlotAvailable){unparkcount++;}
            }
        }
        System.out.println("Available spots after unparking vehicle1" + unparkcount );
        System.out.println("Amount after"+ ticket1.getVehicle().license + "unpark: " + amount);

    }
}