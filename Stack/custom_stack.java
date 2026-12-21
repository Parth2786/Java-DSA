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

    public void pop(){
        if (isEmpty()) {
            throw new IllegalStateException("Stack is Empty Cannot Pop.");
        }
        int popped = arr[top];
        top--;
        System.out.println("Element Popped : " + popped);
    }
    public boolean isFull(){
        return top == size - 1;
    }
    public boolean isEmpty(){
        return top == -1;
    }
    public int peek(){
        if(isEmpty()){
            throw new IllegalStateException("Stack is Empty No Peak Element.");
        }
        return arr[top];
    }

    public void display(){
        for (int i = top; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        custom_stack stack = new custom_stack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        stack.display();

        System.out.println(stack.peek());
        stack.pop();
        stack.display();

    }
}
