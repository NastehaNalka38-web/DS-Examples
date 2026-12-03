import java.util.Stack;
public class Main {
    public static void main(String[] args){
        Stack <Integer> s1 = new Stack<>();
        //add element to the stack
        s1.push(10);
        s1.push(20);
        s1.push(30);

        //display
        System.out.println("Original items of stack: " + s1);

        //access the top element using peek()
        int top = s1.peek();
        System.out.println("Top Element: " + top);
        System.out.println("After accesiing the top element: " + s1);

        //remove element using pop()
        int remove = s1.pop();
        System.out.println("Removed element: " + remove);
        System.out.println("stack after removing element: " + s1);

        //add new element using push()
        s1.push(90);
        System.out.println("after ading new element: " + s1);
    }
}