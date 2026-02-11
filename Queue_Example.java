import java.util.LinkedList;
import java.util.Queue;

public class Queue_Example {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();

        queue.add(34);
        queue.add(37);
        queue.add(36);
        queue.add(98);

        System.out.println(queue);
        System.out.println(queue.peek());
        queue.remove(34);
        System.out.println(queue);
    }
}
