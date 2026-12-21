import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.SynchronousQueue;

public class zad14 {
    public static void main(String[] args){
        Queue<String> clients = new ArrayDeque<>();
        clients.offer("Andrzej Kmicic");
        clients.offer("Stary Subiekt");
        clients.offer("Ogień");
        clients.offer("Miecz");
        clients.offer("Pierogi");

        for(String client : clients){
            System.out.println(clients.peek());
            clients.poll();
        }

        /*System.out.println("\nPo:");

        for(String client : clients){
            System.out.println(client);
        }*/
    }
}
