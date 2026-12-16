package zad16;

import java.util.ArrayList;
import java.util.Arrays;

public class ReservationService {
    private static ArrayList<Seat> Seats =  new ArrayList<>();

    /*public ReservationService(Seat[] seats) {
        for(Seat seat : seats){
            addSeat(seat);
        }
    }*/

    public static ArrayList<Seat> getSeats(){
        return Seats;
    }

    public static void addSeat(Seat seat) {
        if(seat != null
            && seat.getId() > 0
            && !alreadyExists(seat)
        ){
                Seats.add(seat);
        }
    }

    public static boolean alreadyExists(Seat seat){
        for (Seat s : Seats){
            if(seat.equals(s)){
                return true;
            }
        }
        return false;
    }

    public static Seat findSeat(int seatNumber){
        for(Seat seat : Seats) {
            if(seat.getId() == seatNumber){
                return seat;
            }
        }
        return null;
    }

    public static void reserve(int seatNumber) throws SeatAlreadyReservedException {
        if (seatNumber < 1){
            throw new InvalidSeatException("Seat numbers cannot be negative.");
        }
        if(findSeat(seatNumber) == null){
            throw new InvalidSeatException("Selected seat does not exist.");
        }
        Seat seat = findSeat(seatNumber);
        if(seat.isTaken()){
            throw new SeatAlreadyReservedException("Selected seat is already reserved.");
        } else {
            seat.reserve();
        }
    }
}
