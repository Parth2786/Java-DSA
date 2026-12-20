package Stack;
import java.util.*;


public class java_dequeue {
    public static void main(String[] args) {
        Deque<Integer> dequeue = new ArrayDeque<>();
        dequeue.add(10);
        dequeue.addFirst(100);
        dequeue.addLast(1000);
        dequeue.removeLast();
        dequeue.removeFirst();
        System.out.println(dequeue);

    }
}
