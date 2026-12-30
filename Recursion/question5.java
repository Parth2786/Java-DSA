package Recursion;

public class question5 {
    public static void main(String[] args) {
        System.out.println(sum_digits(356));
    }
    public static int sum_digits(int n){
        if(n == 0){
            return 0;
        }
        return (n % 10) + sum_digits(n / 10);
    }
}
