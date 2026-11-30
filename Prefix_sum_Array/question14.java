package Prefix_sum_Array;

public class question14 {

    // This is the leetcode question number 238 in which we have to return the product of the array elements except the number itself.

    public static int[] product_except_self(int[] nums){
        int n = nums.length;
        int[] prefix = new int[n];
        int[] suffix = new int[n];
        int[] ans = new int[n];
        prefix[0] = 1;
        for (int i = 1; i < ans.length; i++) {
            prefix[i] = prefix[i - 1] * nums[i - 1];
        }
        suffix[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }
        for (int i = 0; i < ans.length; i++) {
            ans[i] = prefix[i] * suffix[i];
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {-1,1,0,-3,3};
        int[] answer = product_except_self(nums);
        for (int i : answer) {
            System.out.print(i + " ");
        }
    }
}
