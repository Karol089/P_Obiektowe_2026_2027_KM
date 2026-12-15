package zad16;

import java.util.ArrayList;
import java.util.Arrays;

public class ReservationService {
    private ArrayList<Seat> Seats;

    public ReservationService(Seat[] seats) {
        for(Seat seat : seats){
            this.addSeat(seat);
        }
    }

    public void addSeat(Seat seat) {
        if(seat != null
            && seat.getId() > 0
            && !this.alreadyExists(seat)
        ){
                this.Seats.add(seat);
        }
    }

    public boolean alreadyExists(Seat seat){
        for (Seat s : this.Seats){
            if(seat.getId() == s.getId()){
                return true;
            }
        }
        return false;
    }

    public Seat findSeat(int seatNumber){
        for(Seat seat : this.Seats) {
            if(seat.getId() == seatNumber){
                return seat;
            }
        }
        return null;
    }

    public static void reserve(int seatNumber) throws SeatAlreadyReservedException{
        Seat seat = this.findSeat(seatNumber); // to fix
    }
}
