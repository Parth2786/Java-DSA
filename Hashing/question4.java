package Hashing;
import java.util.*;

public class question4 {

    // This is the leetcode question number 1748 in which we have to find the sum of the all the unique elements present in the array.

    public static int unique_element(int[] nums){

        // This is the code for solving the question by using the simple hashing and hash array.

        int[] hash = new int[101];
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
        }
        int sum = 0;
        for (int i = 0; i < hash.length; i++) {
            if (hash[i] == 1) {
                sum += i;
            }
        }
        return sum;
    }
    public static int unique_element_1(int[] nums){

        // This is the code for solving the question by using the Hashmaps.
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) == 1) {
                sum += nums[i];
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,2};
        System.out.println(unique_element(nums));
        System.out.println(unique_element_1(nums));
    }
}
