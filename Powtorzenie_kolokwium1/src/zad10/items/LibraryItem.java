package zad10.items;

public abstract class LibraryItem {
    private int id = 0;
    private String title;
    private static int numberOfItems = 0;

    public LibraryItem(int id, String title) {
        if(id > 0 && title != null && !(title.isBlank())) {
            this.id = id;
            this.title = title;
            numberOfItems++;
        }
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public static final int getNumberOfItems() {
        return numberOfItems;
    }

    public abstract int getLoanDays();

    public String getInformation(){
        return String.format("Title: %s \nCan be loaned for %d days at most.",
                this.title, this.getLoanDays());
    }

    @Override
    public String toString() {
        return String.format("%s: %s - %d days\n",
                this.getClass().getSimpleName(), this.title, this.getLoanDays());
    }
}
