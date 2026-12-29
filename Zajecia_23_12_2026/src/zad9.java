import java.util.List;

public class zad9 {
    public static void main(String[] args){
        List<String> names = List.of(
                "Anna", "Jan", "Aleksandra",
                "Piotr", "Alicja"
        );

        List<String> filtered = names.stream(
        ).filter(value -> value.matches("A.*")
        ).filter(value -> value.length() > 4
        ).map(String::toUpperCase
        ).toList();

        System.out.println(filtered);
    }
}
