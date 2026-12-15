package Hashing;

public class question17 {

    // This is the leetcode question number 2206 in which we have to return the Return true if nums can be divided into n pairs, otherwise return false.

    public static boolean divide_array(int[] nums){
        int[] hash = new int[501];
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
        }
        for (int i = 0; i < hash.length; i++) {
            if (hash[i] % 2 != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] nums = {3,2,3,2,2,2};
        System.out.println(divide_array(nums));
    }
}
