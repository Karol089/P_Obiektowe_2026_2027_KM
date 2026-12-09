package zad4;

public class Main {
    public static void main(String[] args) {
        String email1 = "correct@email.com";
        String email2 = "incorrect.email.com";
        String email3 = "incorrect@email";
        String[] emails = {email1, email2, email3};

        for(String email : emails){
            try {
                EmailValidator.validateEmail(email);
                System.out.printf("Email %s is correct.\n\n", email);
            } catch (InvalidEmailException exception) {
                System.out.printf("Email %s is incorrect.\n%s\n\n",
                        email, exception.getMessage());
            }
        }

    }

}