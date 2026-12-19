package Hashing;
import java.util.*;
public class question24 {

    // In this question we have to find the total subarrays whose XOR equals to k;

    public static int subarrays_count(int[] nums, int k){
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int xor = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            xor = xor ^ nums[i];
            int x = xor ^ k;
            count += map.getOrDefault(x, 0);
            map.put(xor, map.getOrDefault(xor, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {4,2,2,6,4};
        int k = 6;
        System.out.println(subarrays_count(nums, k));
    }
}
