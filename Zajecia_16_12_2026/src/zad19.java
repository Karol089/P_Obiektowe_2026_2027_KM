import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class zad19 {
    public static void main(String[] args){
        List<String> original =  new ArrayList<>(List.of("C", "D"));

        List<String> view = Collections.unmodifiableList(original);

        // view.add("BlueRay"); // error
        original.add("BlueRay");
        System.out.println(view);
    }
}
