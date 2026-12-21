import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class zad16 {
    public static void main(String[] args){
        List<Integer> values = new ArrayList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8));

        /*for(Integer value : values){
            if (value % 2 == 0){
                values.remove(value);
            }
        }*/
        // exception thrown

        Iterator<Integer> iterator = values.iterator();

        while(iterator.hasNext()){
            int value = iterator.next();
            if(value % 2 == 0){
                iterator.remove();
            }
        }

        for(Integer value : values){
            System.out.println(value);
        }
    }
}
