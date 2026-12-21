
import java.util.ArrayList;
import java.util.List;

public class zad7 {
    public static void main(String[] args) {
        List<Integer> testListInt = new ArrayList<>();
        List<Number> testListNumber = new ArrayList<>();
        List<Object> testListObject = new ArrayList<>();

        addDefaults(testListInt);
        addDefaults(testListNumber);
        addDefaults(testListObject);

        List[] lists = {testListInt, testListNumber, testListObject};

        for(List list : lists){
            System.out.println(list + "\n");
        }
    }

    public static void addDefaults(List<? super Integer> values){
        for(int i = 10; i < 31; i += 10){
            values.add(i);
        }
        //Integer testInt = values.get(0); // error
        //Number testNum = values.get(0); // error
        //Object testObj = values.get(0); // works
    }
}
