package Hashing;
import java.util.*;


public class question3 {

    // This is the leetcode question number 3005 in which we have to find the total frequency such that all have the maximum frequency.

    public static int max_freq_element(int[] nums){
        int[] hash = new int[101];
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
        }
        int max = hash[0];
        for (int i = 1; i < hash.length; i++) {
            if (hash[i] >= max) {
                max = hash[i];
            }
        }
        int total = 0;
        for (int i = 1; i < hash.length; i++) {
            if (max == hash[i]) {
                total += hash[i];
            }
        }
        return total;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,2,3,1,4};
        System.out.println(max_freq_element(nums));
    }
}
