import java.util.function.Predicate;

public class zad2 {
    public static void main(String[] args){
        String test = "Alakablam2";
        Predicate<String> notBlank = text -> !text.isBlank();
        Predicate<String> longEnough = text -> text.length() > 4;
        Predicate<String> hasNum = text -> text.matches(".*[0-9].*");

        Predicate<String> passwordValidator = notBlank.and(longEnough).and(hasNum);

        System.out.println(passwordValidator.test(test));
    }
}
