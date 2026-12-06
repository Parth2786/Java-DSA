package Hashing;
import java.util.*;
public class Precompution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        // Precompute
        int[] hash = new int[13];
        for (int i = 0; i < n; i++) {
            hash[arr[i]] += 1;
        }


        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int number = sc.nextInt();
            System.out.println(hash[number]);
        }
    }
}
