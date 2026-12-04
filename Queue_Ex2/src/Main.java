public class Main {
    public static void main(String[] args) {

        LinkedQueue <Integer> linkedQueue = new LinkedQueue<>();

        linkedQueue.enqueue(10);
        linkedQueue.enqueue(40);
        linkedQueue.enqueue(60);
        linkedQueue.enqueue(90);

        System.out.println("Original queues elements ");
        linkedQueue.printQueue();
        linkedQueue.dequeue();
        System.out.println("elements after dequeue operation");
        linkedQueue.printQueue();
        linkedQueue.enqueue(100);
        System.out.println("elements after enqueue operation");
        linkedQueue.printQueue();
        System.out.println("the front element: " + linkedQueue.first());
    }
}

class emptyQueueException extends RuntimeException{
    emptyQueueException(){
        super("Queue is empty!");
    }
}