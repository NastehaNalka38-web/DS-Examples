
public class CircularArrayQueue<T> {

    private Node<T> head;
    private Node<T> tail;
    private int counter;

    CircularArrayQueue(int capacity) {
        head = null;
        tail = null;
        counter = 0;
    }

    public void enqueue(T element) {

        Node<T> node = new Node<>(element);

        if (isEmpty()) {
            head = node;
            tail = node;
            tail.setNext(head);
        } else {
            tail.setNext(node);
            tail = node;
            tail.setNext(head);
        }

        counter++;
    }

    public T dequeue() throws emptyQueueException {

        if (isEmpty()) {
            throw new emptyQueueException();
        }

        T result = head.getElement();

        if (counter == 1) {
            head = null;
            tail = null;
        } else {
            head = head.getNext();
            tail.setNext(head);
        }

        counter--;

        return result;
    }

    public boolean isEmpty() {
        return counter == 0;
    }

    public T first() throws emptyQueueException {

        if (isEmpty()) {
            throw new emptyQueueException();
        }

        return head.getElement();
    }

    public int size() {
        return counter;
    }

    public void printQueue() throws emptyQueueException {

        if (isEmpty()) {
            throw new emptyQueueException();
        }

        Node<T> current = head;

        for (int i = 0; i < counter; i++) {
            System.out.println("Printing " + current.getElement());
            current = current.getNext();
        }

        System.out.println();
    }
}
