package zad16;

public class Seat {
    private final int id;
    private boolean isTaken = false;

    public Seat(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public boolean isTaken() {
        return isTaken;
    }

    public void reserve(){
        this.isTaken = true;
    }

    public boolean equals(Seat seat) {
        if(this.getId() == seat.getId()){
            return true;
        }
        return false;
    }
}
