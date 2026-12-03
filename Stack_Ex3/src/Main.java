import java.util.Stack;
public class Main {
    public static void main(String[] args){

        Stack <Integer> s1 = new Stack<>();

        // check if stack is not empty
        if(!s1.empty())
            s1.pop();
        else
            System.out.println("Stack is empty!");

    }
}