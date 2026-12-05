import java.util.LinkedList;
import java.util.Queue;
public class Main {
    public static void main(String[] args) {

        Queue <Integer> numbers = new LinkedList<>();
        numbers.add(5);
        numbers.add(10);
        numbers.add(15);
        System.out.println("Elements in the Queues: " + numbers);

        int a = numbers.remove();
        int b = numbers.remove();
        System.out.println("Removed: " + a + " And " + b);

        numbers.add(20);
        System.out.println("After adding: " + numbers);

        System.out.println("--- adding the remaining numbers ---");
        int sum = 0;

        while (!numbers.isEmpty()){
            sum += numbers.remove();
        }
        System.out.println("Sum of remaining elements: " + sum);
    }
}