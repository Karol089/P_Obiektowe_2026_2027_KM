package zad16;

public class Main {
    public static void main(String[] args) {
        Seat[] seats = {
                new Seat(0),
                new Seat(1),
                new Seat(2),
                new Seat(3),
                new Seat(3),
                new Seat(4)
        };
        for(Seat seat : seats){
            ReservationService.addSeat(seat);
        }
        /*for (Seat seat : ReservationService.getSeats()){
            System.out.println(seat.getId());
        }*/

        try {
            ReservationService.reserve(1);
            //System.out.println(ReservationService.findSeat(1).isTaken());
            ReservationService.reserve(2);
            //ReservationService.reserve(2); // SeatAlreadyReservedException
            //ReservationService.reserve(20); // InvalidSeatException
            //ReservationService.reserve(-1); // InvalidSeatException
        } catch (SeatAlreadyReservedException exception) {
            System.out.println("Cannot reserve seat: " + exception.getMessage());
        }

        // SeatAlreadyReservedException jest checked, ponieważ jest to stosunkowo częste zdarzenie
        // związane z typowym zachowaniem urzytkownika, więc musi być prawidłowo obsłużone
        // InvalidSeatException jest unchecked, ponieważ reprezentuje sytuację skrajną, na którą
        // interfejs użytkownika w ogóle nie powinien powzwolić
    }
}