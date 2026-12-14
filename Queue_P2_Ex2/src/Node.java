public class Node<T> {
    private T element;
    private Node<T> next;

    Node(){
        element = null;
        next = null;
    }
    Node(T element){
        this.element = element;
        next = null;
    }

    public void setElement(T element){
        this.element = element;
    }

    public T getElement(){
        return element;
    }

    public void setNext(Node<T> next){
        this.next = next;
    }

    public Node<T> getNext(){
        return next;
    }
}