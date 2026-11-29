import java.util.Stack;

public class Main {
    public static void main(String[] args) {


        Stack <String> stack = new Stack<>();

        stack.push("Apple");
        stack.push("Banana");
        stack.push("Orange");
        stack.push("Coconut");

        System.out.println(stack);

        stack.pop();

        System.out.println(stack);
        stack.push("Watermelon");
        System.out.println(stack);
        stack.push("Coconut");

        System.out.println(stack);

        stack.pop();
        System.out.println(stack);

    }
}