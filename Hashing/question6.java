package Hashing;

public class question6 {

    // This is the leetcode question number 1365 in which we have to find the total numbers which are smaller than the current number.

    public static int[] smaller_than_current(int[] nums){
        int[] hash = new int[101];
        for (int i = 0; i < nums.length; i++) {
            hash[nums[i]]++;
        }
        for (int i = 1; i < hash.length; i++) {
            hash[i] = hash[i] + hash[i - 1];
        }
        int[] ans = new int[nums.length];
        for (int i = 0; i < ans.length; i++) {
            if (nums[i] == 0) {
                ans[i] = 0;
            }
            else{
                ans[i] = hash[nums[i] - 1];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {8,1,2,2,3};
        int[] answer = smaller_than_current(nums);
        for (int i = 0; i < answer.length; i++) {
            System.out.print(answer[i] + " ");
        }
    }
}
