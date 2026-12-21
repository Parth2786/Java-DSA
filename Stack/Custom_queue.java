package Stack;
import java.util.*;

// Implementing the Custom Queue.


class custom_queue {

    int[] arr;
    int size;
    int front;
    int rear;

    public custom_queue(int size){
        this.size = size;
        arr = new int[size];
        front = -1;
        rear = -1;
    }

    public boolean isFull(){
        return rear == size - 1;
    }
    public boolean isEmpty(){
        return rear == -1;
    }

    public void insert(int value){
        if (isFull()) {
            throw new IllegalStateException("Queue is Overflow.");
        }
        if (front == -1) {
            front = 0;
        }
        rear++;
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
            front++;
        }
        System.out.println("Element Removed : " + removed);
    }

    public int peek(){
        if (isEmpty()) {
            throw new IllegalStateException("Queue is Empty");
        }
        return arr[front];
    }

    public void display(){
        if (isEmpty()) {
            throw new IllegalStateException("Queue is Empty.");
        }
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    public static void main(String[] args) {
        custom_queue queue = new custom_queue(5);

        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);
        queue.insert(50);

        queue.display();
        System.out.println(queue.peek());
        queue.remove();
        queue.display();
    }
}
