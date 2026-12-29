import java.util.function.Function;

public class zad3 {
    public static void main(String[] args){
        Function<String, String> trim = String::trim;
        Function<String, Integer> length = String::length;

        String test = "  Java  ";

        System.out.printf("Original text: %s\nTrimmed Length: %d\n",
                test, trim.andThen(length).apply(test));
    }
}
