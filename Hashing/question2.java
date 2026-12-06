package Hashing;
import java.util.*;

public class question2 {

    // This is the leetcode question number 1512 in which we have to find the numbers of good pairs in which we have to find the pairs which are i < j and nums[i] == nums[j].

    public static int good_pairs(int[] nums){
        int[] hash = new int[101];
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
        }
        int count = 0;
        for (int i = 1; i < hash.length; i++) {
            count += (hash[i] * (hash[i] - 1) / 2);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] nums = {1,2,3,1,1,3};
        System.out.println(good_pairs(nums));
    }
}
