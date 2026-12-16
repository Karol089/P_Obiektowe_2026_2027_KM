package zad17;

public class DataBase  implements mySaver {

    @Override
    public void save(Object obj) {
        System.out.println("Saving data in database...");
    }

    public void saveUser(User user) throws InvalidUserException {
        if (user == null) {
            throw new InvalidUserException("No user provided or provided user is nonexistent.");
        }

        if (user.getName() == null || user.getName().isBlank()) {
            throw new InvalidUserException("Provided user has no name.");
        }

        this.save(user);
    }
}
