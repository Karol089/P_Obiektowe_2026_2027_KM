import java.util.Comparator;

public class zad6 {
    public static void main(String[] args){
        new Comparator<String>() {
            @Override
            public int compare(String first, String second) {
                return Integer.compare(first.length(), second.length());
            }
        };

        Comparator<String> byLenght = (first, second) ->
                Integer.compare(first.length(), second.length());
    }
}
