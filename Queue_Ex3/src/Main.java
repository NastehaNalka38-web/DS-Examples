import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        Queue <String> message = new LinkedList<>();

        message.offer("Hello everyone!");
        message.offer("This is Nasteha CA244");
        message.offer("Frontend Developer to FullStack Developer");

        System.out.println("waiting: " + message.size());

        String msg;

        while ((msg = message.poll()) != null){
            System.out.println("Delivered: " + msg);
        }

        System.out.println("Is the Queue Empty? " + message.isEmpty());
    }
}