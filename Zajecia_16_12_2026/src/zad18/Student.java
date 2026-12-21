package zad18;

public class Student {
    private final int albumNumber;
    private String name;

    public Student(int albumNumber, String name) {
        this.albumNumber = albumNumber;
        this.name = name;
    }

    public int getAlbumNumber() {
        return albumNumber;
    }

    public String getName() {
        return name;
    }

    public void changeName(String newName){
        if(newName != null && !newName.isBlank()){
            this.name = newName;
        }
    }

    @Override
    public boolean equals(Object obj) {
        Student other = (Student) obj;
        if(this.albumNumber == other.albumNumber){
            return true;
        }
        return false;
    }

    @Override
    public int hashCode() {
        return this.albumNumber * 2 / 10;
    }
}
