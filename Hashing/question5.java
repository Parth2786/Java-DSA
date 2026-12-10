package Hashing;

public class question5 {

    // This is the leetcode question number 1207 in which we have to return true if the number of occurrences of each value in the array is unique or false otherwise.

    public static boolean unique_occurences(int[] nums){
        int[] hash = new int[2001];
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i] + 1001]++;
        }
        int[] hashh = new int[nums.length + 1];
        for (int i = 1; i < hash.length; i++) {
            if (hash[i] > 0) {
                hashh[hash[i]]++;
            }
        }
        for (int i = 1; i < hashh.length; i++) {
            if (hashh[i] > 1) {
                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {
        int[] nums = {1,2,2,1,1,3};
        System.out.println(unique_occurences(nums));
    }
}
