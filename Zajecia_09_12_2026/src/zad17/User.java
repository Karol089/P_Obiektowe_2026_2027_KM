package zad17;

public class User {
    private String name;

    public User(String name) {
        if(!name.isBlank()){
            this.name = name;
        }
    }

    public String getName() {
        return name;
    }

    public void changeName(String name) {
        if(!name.isBlank()){
            this.name = name;
        }
    }
}
