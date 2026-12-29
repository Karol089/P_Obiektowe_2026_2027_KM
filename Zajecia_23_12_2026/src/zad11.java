import java.util.List;

public class zad11 {
    public static void main(String[] args){
        List<List<String>> groups = List.of(
                List.of("Elizabeth", "Swan"),
                List.of("Jack", "Sparrow"),
                List.of("William", "Turner"),
                List.of("Jack", "In a box"),
                List.of("Bill", "Turner")
        );

        List<String> result = groups.stream()
                .flatMap(List::stream)
                .distinct()
                .sorted(String::compareTo)
                .toList();

        System.out.println(result);
    }
}
