package Recursion;

public class question6 {
    public static void main(String[] args) {
        int sum = sum_digits(234);
        int product = product_digits(234);
        System.out.println(product - sum);
    }
    public static int sum_digits(int n){
        if(n == 0){
            return 0;
        }
        return (n % 10) + sum_digits(n / 10);
    } 
    public static int product_digits(int n){
        if(n == 0){
            return 1;
        }
        return (n % 10) * product_digits(n / 10);
    } 
}
