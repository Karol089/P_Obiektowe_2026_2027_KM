package zad4;

public class EmailValidator {
    public static void validateEmail(String email) throws InvalidEmailException {
        if(email.isBlank()
                || !email.contains("@")
                || !email.substring(email.indexOf("@")).contains(".")
        ){
            throw new InvalidEmailException("Please insert proper e-mail adress.");
        }
    }
}
