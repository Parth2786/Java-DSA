package Stack;
import java.util.*;

// Implmentation of the circular queue.


class circular_queue {

    int[] arr;
    int front;
    int rear;
    int size;

    public circular_queue(int size){
        this.size = size;
        arr = new int[size];
        front = -1;
        rear = -1;
    }

    public void insert(int value){
        if (isFull()) {
            throw new IllegalStateException("Queue is Overflow.");
        }
        if (isEmpty()) {
            front = 0;
        }
        rear = (rear + 1) % arr.length;
        arr[rear] = value;
        System.out.println("Element Inserted.");
    }

    public void remove(){
        if (isEmpty()) {
            throw new IllegalStateException("Queue is Empty.");
        }
        int removed = arr[front];
        if (front == rear) {
            front = -1;
            rear = -1;
        }
        else{
            front = (front + 1) % arr.length;
        }
        System.out.println("Element Removed : " + removed);
    }

    public boolean isEmpty(){
        return front == -1;
    }
    public boolean isFull(){
        return (rear + 1) % arr.length == front;
    }


    public void display(){
        if (isEmpty()) {
            throw new IllegalStateException("Queue is Empty.");
        }
        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear) {
                break;
            }
            i = (i + 1) % arr.length;
        }
        System.out.println();
    }

    public void peek(){
        if (isEmpty()) {
            throw new IllegalStateException("Queue is Empty.");
        }
        System.out.println(arr[front]);
    }


    public static void main(String[] args) {
        circular_queue queue = new circular_queue(5);

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);
        queue.insert(50);
        queue.display();

        queue.peek();
        queue.remove();
        queue.display();
    }
}
