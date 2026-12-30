import java.util.ArrayList;
import java.util.List;

public class zad23 {
    public static void main(String[] args){

        List<String> names = List.of(
                "Almost", "Done", "With", "These", "Tasks", ":D"
        );

        //List<String> result = new ArrayList<>();

        List<String> result = names.stream()
                .filter(name -> name.length() >= 5)
                .toList();

        System.out.println(result);
    }
}
