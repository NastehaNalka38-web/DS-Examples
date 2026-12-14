import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {
        LinkedQueue<Integer> q = new LinkedQueue<>();
        q.enqueue(5);
        q.enqueue(10);
        q.enqueue(15);
        q.printQueue();
        System.out.println("Removed: " + q.dequeue());
        q.printQueue();
        System.out.println("First: " + q.first());
        System.out.println("Size: " + q.size());
    }
    
}

class emptyQueueException extends RuntimeException{
    emptyQueueException(){
        super("Queue is empty!");
    }
}

