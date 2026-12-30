package Recursion;

public class fibonacci_number {
    public static void main(String[] args) {
        System.out.println(fibonacci_number(7));
    }
    public static int fibonacci_number(int n){
        if (n < 2) {
            return n;
        }
        return fibonacci_number(n - 1) + fibonacci_number(n - 2); 
    }
}
