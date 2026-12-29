import java.util.List;

public class zad12 {
    public static void main(String[] args){
        List<Integer> numbers = List.of(21, 76, 96, 37, 55, 130, 777);

        int firstMatch = numbers.stream()
                .filter(value -> value > 99 && value % 7 == 0)
                .findFirst().orElse(-1);

        System.out.println(firstMatch);
    }
}
