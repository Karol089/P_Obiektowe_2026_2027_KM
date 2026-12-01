package zad10.items;

import zad10.interfaces.Reservable;

public class BoardGame extends LibraryItem implements Reservable {
    private int maxPlayers = 2;
    private boolean reserved = false;

    public BoardGame(int id, String title, int maxPlayers) {
        super(id, title);
        if(maxPlayers > 0 && maxPlayers < 11){
            this.maxPlayers = maxPlayers;
        }
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public void setMaxPlayers(int maxPlayers) {
        if(maxPlayers > 0 && maxPlayers < 11){
            this.maxPlayers = maxPlayers;
        }
    }

    @Override
    public int getLoanDays() {
        return 14;
    }

    @Override
    public void reserve() {
        this.reserved = true;
    }

    @Override
    public boolean isReserved() {
        return reserved;
    }
}
