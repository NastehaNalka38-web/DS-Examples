public class LinkedQueue<T>{
    private Node<T> head;
    private Node<T> tail;
    private int counter;

    LinkedQueue(){
        head = null;
        tail = null;
        counter = 0;
    }

    public void enqueue(T element){

        Node <T> node = new Node<>(element);

        if(isEmpty()) {
            head = node;
        }
        else {
            tail.setNext(node);
        }
        tail = node;
        counter++;
    }

    public T dequeue() throws emptyQueueException {
        if(isEmpty()){
            throw new emptyQueueException();
        }
        T result = head.getElement();
        head = head.getNext();
        counter--;
        if(isEmpty()){
            tail = null;

        }
        return result;
    }

    public boolean isEmpty(){
        return counter == 0;
    }

    public T first() throws emptyQueueException{
        if(isEmpty()){
            throw new emptyQueueException();
        }
        return head.getElement();
    }

    public int size(){
        return counter;
    }

    public void printQueue() throws emptyQueueException{
        if(isEmpty())
            throw new emptyQueueException();

        Node<T> current = head;
        while (current!= null){
            System.out.println("Printing " + current.getElement() + " ");
            current = current.getNext();
        }
        System.out.println();
    }

}
