import java.util.function.Consumer;
import java.util.function.Supplier;

public class zad4 {
    public static void main(String[] args){
        Supplier<String> textSupp = () -> "Example text";
        Consumer<String> textCons = text -> System.out.println("[LOG] " + text);

        textCons.accept(textSupp.get());
    }
}
