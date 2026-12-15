package Hashing;
import java.util.*;

public class question15 {

    // This is the leetcode question number 169 in which we have to return the element which appears more n/2 times in the array.

    public static int majority_element(int[] nums){
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }
        for (int key: map.keySet()) {
            if (map.get(key) > nums.length/2) {
                return key;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {3,2,3};
        System.out.println(majority_element(nums));
    }
}
