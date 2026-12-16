package zad17;

public class Main {
    public static void main(String[] args) {
        DataBase db = new DataBase();
        User[] users = {
                new User("Jan"),
                new User(""),
                null
        };

        for(User user : users) {
            try {
                db.saveUser(user);
                System.out.println();
            } catch (InvalidUserException e) {
                System.out.println("Could not save into database: " + e.getMessage() + "\n");
            }
        }
    }
}