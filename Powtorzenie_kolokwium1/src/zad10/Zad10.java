package zad10;

import zad10.interfaces.Reservable;

import zad10.items.*;

import java.util.Arrays;

public class Zad10 {
    public static void main(String[] args){
        LibraryItem[] items = {
                new Book(1, "The Hobbit", "Fantasy"),
                new Magazine(2, "RubberDuck debugging in practise", "A wise man"),
                new BoardGame(3, "Chess 2.0", 3)
        };

        Library myLibrary = new Library(Arrays.stream(items).toList());

        for(LibraryItem item : items){
            myLibrary.printLoanInformation(item);
        }

        // System.out.println("\n" + myLibrary.giveItems());

        Reservable example = new Reservable() {
            private boolean reserved = false;

            @Override
            public void reserve() {
                this.reserved = true;
            }

            @Override
            public boolean isReserved() {
                return this.reserved;
            }
        };

        System.out.println();
        System.out.println(example.isReserved());
        example.reserve();
        System.out.println(example.isReserved());
    }
}
