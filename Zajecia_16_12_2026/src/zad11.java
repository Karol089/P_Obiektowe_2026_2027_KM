import java.util.*;

public class zad11 {
    public static void main(String args[]){
        List<String> mentalState = Arrays.asList(
                "crumbling", "decaying", "restless", "crumbling");

        Set<String> mentalStateSet = unique(mentalState);

        System.out.println(mentalStateSet);


    }

    public static <T> Set<T> unique(List<T> values){
        return new LinkedHashSet<>(values);
    }
}
