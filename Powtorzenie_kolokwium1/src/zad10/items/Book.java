package zad10.items;

public class Book extends LibraryItem {
    private String genre = "Unspecified";

    public Book(int id, String title, String genre) {
        super(id, title);
        if(genre != null && !(genre.isBlank())){
            this.genre = genre;
        }
    }

    public String getGenre() {
        return genre;
    }

    @Override
    public int getLoanDays() {
        return 30;
    }
}
