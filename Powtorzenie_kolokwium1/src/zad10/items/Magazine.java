package zad10.items;

public class Magazine extends LibraryItem {
    private String publisher = "Unknown";

    public Magazine(int id, String title, String publisher) {
        super(id, title);
        if(publisher != null && !(publisher.isBlank())){
            this.publisher = publisher;
        }
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        if(publisher != null && !(publisher.isBlank())){
            this.publisher = publisher;
        }
    }

    @Override
    public int getLoanDays() {
        return 7;
    }
}
