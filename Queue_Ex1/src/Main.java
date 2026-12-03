import java.util.LinkedList;
import java.util.Queue;

public class Main {
    public static void main(String[] args) {

        Queue <String> printer = new LinkedList<>();

        printer.add("report.pdf");
        printer.add("note.docx");
        printer.add("photo.png");

        System.out.println("Jobs waiting: " + printer);
        System.out.println("Next to print: " + printer.peek());

        System.out.println("Printing: " + printer.remove());

        System.out.println("Jobs left: " + printer.size());
        System.out.println("Queue now: " + printer);

    }
}