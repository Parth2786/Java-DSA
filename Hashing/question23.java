package Hashing;

import java.util.*;

public class question23 {

    // This is the leetcode question number 560 in which we have to return the total number of subarrays whose sum is equal to k.

    public static int subarrays_equals_k(int[] nums, int k){
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);
        int sum = 0;
        int count = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (map.containsKey(sum - k)) {
                count += map.get(sum - k);
            }
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3};
        int k = 3;
        System.out.println(subarrays_equals_k(nums, k));
    }
}
