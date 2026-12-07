import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        Queue <String> patients = new LinkedList<>();
        patients.add("sarah");
        patients.add("farah");

        //doctor sees 3 patients but only 2 are waiting
        for (int i = 1; i <= 3; i++){
            if(!patients.isEmpty())
                System.out.println("Doctor sees: " + patients.remove());
            else
                System.out.println("No patients remaining");
        }
        // Safe methods on an empty queue return null (no crash)
        System.out.println("peek(): " + patients.peek());
        System.out.println("poll(): " + patients.poll());

    }
}