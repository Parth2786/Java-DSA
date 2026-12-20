package Stack;
import java.util.*;

// Implementing the custom stack using the arrays.

class custom_stack {

    int[] arr;
    int size;
    int top;

    // Constructor
    custom_stack(int size){
        this.size = size;
        arr = new int[size];
        top = -1;
    }

    public void push(int value){
        if (isFull()) {
            System.out.println("Stack Overflow.");
            return;
        }
        top++;
        arr[top] = value;
        System.out.println("Element Inserted.");
    }

    public int pop(){
        if (isEmpty()) {
            throw new IllegalStateException("Stack is Empty Cannot Pop.");
        }
        int popped = arr[top];
        top--;
        return popped;
    }
    public boolean isFull(){
        return top == size - 1;
    }
    public boolean isEmpty(){
        return top == -1;
    }

    public static void main(String[] args) {
        
    }
}
