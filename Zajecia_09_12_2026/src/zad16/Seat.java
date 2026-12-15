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
}
