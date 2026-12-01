package zad10;

import zad10.items.LibraryItem;

import java.util.List;

public class Library {
    private List<LibraryItem> items;
    private boolean isOpen = false;

    public Library(List<LibraryItem> items) {
        this.items = List.copyOf(items);
    }

    public List<LibraryItem> getItems() {
        return List.copyOf(this.items);
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public void addItem (LibraryItem item){
        if(item.getId() > 0){
            this.items.add(item);
        }
    }

    public void rmItem(LibraryItem item){
        this.items.remove(item);
    }

    public String giveItems(){
        String itemsS = "";
        for(LibraryItem item : items){
            itemsS += item.toString();
        }
        return itemsS;
    }

    public void printLoanInformation(LibraryItem item){
        if(item.getId() > 0){
            System.out.printf(item.toString());
        }
    }

    public void open(){
        this.isOpen = true;
    }

    public void close(){
        this.isOpen = false;
    }
}
