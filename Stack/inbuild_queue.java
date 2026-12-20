package Stack;
import java.util.*;

// Implementation of the inbuild queue provided by the java.

public class inbuild_queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        queue.add(50);

        System.out.println(queue.peek());
        System.out.println(queue.remove(10));
    }
}
