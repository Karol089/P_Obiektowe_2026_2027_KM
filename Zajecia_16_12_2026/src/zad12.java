import java.util.*;

public class zad12 {
    public static void main(String[] args){
        List<String> words = Arrays.asList(
                "war", "death", "pestilence", "Jeff",
                "war", "bananas", "wait", "what"
        );

        Map<String, Integer> usageMap = wordCount(words);

        for(Map.Entry<String, Integer> entry : usageMap.entrySet()){
            System.out.printf("%s --> %d\n", entry.getKey(), entry.getValue());
        }

    }

    public static Map<String, Integer> wordCount(List<String> words){
        Set<String> uniqueWords = new LinkedHashSet<>(words);
        Map<String, Integer> countMap = new HashMap<>();

        for(String position : uniqueWords){
            countMap.put(position, countStrs(words, position));
        }
        return countMap;
    }

    public static int countStrs(List<String> list, String key){
        int counter = 0;
        for(String position : list){
            if(position.equals(key)){
                counter++;
            }
        }
        return counter;
    }
}
