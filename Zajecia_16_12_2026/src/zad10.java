import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class zad10 {
    public static void main(String[] args){
        List<String> info = new ArrayList<>();

        info.add("I am tired :(");
        info.add("Like, really tired");
        info.add("It is what it is, i guess");
        System.out.println(info.get(0) + "\n");
        info.set(0, "I am still tired :(");
        info.remove(0);
        System.out.println(info.contains("It is what it is, i guess") + "\n");

        for(String line : info){
            System.out.println(line);
        }

        info = new LinkedList<>(info);

    }
}
