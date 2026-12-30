import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class zad24 {
    public static void main(String[] args){

        List<String> names = List.of(
                "Almost", "Done", "With", "These", "Tasks", ":D"
        );

        /*List<String> result = names.stream()
                .filter(name -> name.startsWith("A"))
                .toList();

        //result.add("Adam"); //UnsopportedOperationException, Immutable object is modified
        */

        List<String> result = names.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toCollection(ArrayList::new));

        result.add("Adam");

        System.out.println(result);
    }
}
