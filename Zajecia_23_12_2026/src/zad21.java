import java.util.List;

public class zad21 {
    public static void main(String[] args){

        List<Integer> values = List.of(
                1, 2, 3, 4, 5, 6, 7, 8, 9, 10
        );

        values.stream()
                .filter(value -> {
                            System.out.println(value);
                            return value > 5;
                    }
                )
                .toList();

        // Podany w oryginale strumień niczego nie wyświetla, ponieważ nie zawiera
        // intrukcji terminalnej
        // W celu naprawy dodano polecenie .toList()

        // Lazy evaluation oznacza, że żaden element potoku nie zostanie przetworzony, dopóki
        // nie będzie on zawierał operacji terminalnej
    }
}
