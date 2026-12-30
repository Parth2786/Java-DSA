package Recursion;

// Summing up the n natural numbers using the recursion.

public class question3 {
    public static void main(String[] args) {
        System.out.print(print_sum(5));
    }
    public static int print_sum(int n){
        if (n == 0) {
            return 0;
        }
        return n + print_sum(n - 1);
        
    }
}
