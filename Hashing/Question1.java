package Hashing;

import java.util.*;

public class Question1 {

    // This is the leetcode question number 1394 in which we have to find the largest number which has frequency in the array equal to its value.

    public static int lucky_number(int[] nums){
        int[] hash = new int[501];
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
        }
        int largest = -1;
        for (int i = 1; i < hash.length; i++) {
            if (hash[i] == i) {
                largest = i;
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] nums = {2,2,3,4};
        System.out.println(lucky_number(nums));
    }
}
