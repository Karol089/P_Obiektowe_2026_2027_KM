import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class zad22 {
    public static void main(String[] args){

        List<String> names = List.of(
                "Almost", "Done", "With", "These", "Tasks", ":D"
        );

        Stream<String> stream = names.stream();

        long count = stream.count();

        stream = names.stream();

        Optional<String> first = stream.findFirst();

        System.out.println(count);
        System.out.println(first);

        // Strumień jest obiektem jednorazowym i dalsze go wykorzystywanie po jego zakończeniu
        // najczęściej prowadzi do błędów
    }
}
