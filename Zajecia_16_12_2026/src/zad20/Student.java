package zad20;

public class Student {
    private final int index;
    private String name = "Unknown";

    public Student(int index, String name) {
        if(name != null && !name.isBlank()){
            this.name = name;
        }
        this.index = index;
    }

    public int getIndex() {
        return index;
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
    public String toString() {
        return "Index number: %d\nName: %s\n".formatted(this.index, this.name);
    }
}
