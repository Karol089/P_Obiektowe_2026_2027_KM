import java.util.List;

public class zad8 {
    public static void main(String[] args){
        List<Integer> values = List.of(
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10
        );

        List<Integer> proccessed = values.stream(
        ).filter(
                value -> value % 2 == 0
        ).map(
                value -> value * 10
        ).toList();

        System.out.println(proccessed);
    }
}
