import java.util.function.Predicate;

public class zad2 {
    public static void main(String[] args){
        String test = "Alakablam";
        Predicate<String> notBlank = text -> !text.isBlank();
        Predicate<String> longEnough = text -> text.length() > 4;
        // Predicate<String> hasNum = text -> text.contains() // to finish
    }
}
