import java.util.ArrayDeque;
import java.util.Deque;

public class zad15 {
    public static void main(String[] args){
        Deque<String> commandHistory = new ArrayDeque<>();
        commandHistory.push("Finish your tasks");
        commandHistory.push("Drink water");
        commandHistory.push("Go to sleep");
        commandHistory.push(":)");

        for(String command : commandHistory){
            System.out.println(command);
            commandHistory.pop();
        }

        // commandHistory.pop(); // runtime exception
    }
}
